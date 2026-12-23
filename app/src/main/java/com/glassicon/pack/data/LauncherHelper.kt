package com.glassicon.pack.data

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import com.glassicon.pack.model.LauncherSpec
import com.glassicon.pack.model.SupportLevel

/**
 * Safe launcher discovery & apply helper.
 * Uses only <queries> declared in AndroidManifest.xml (no QUERY_ALL_PACKAGES).
 * Never claims unsupported private Vivo OriginOS apply intents.
 */
object LauncherHelper {

    fun getSupportedLaunchers(context: Context): List<LauncherSpec> {
        val pm = context.packageManager
        val specs = listOf(
            LauncherSpec(
                name = "Nova Launcher",
                packageName = "com.teslacoilsw.launcher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Direct apply via Nova Settings → Look & feel → Icon style.",
                applyAction = "com.teslacoilsw.launcher.APPLY_ICON_THEME",
                applyExtraKey = "com.teslacoilsw.launcher.extra.ICON_THEME_PACKAGE"
            ),
            LauncherSpec(
                name = "Lawnchair",
                packageName = "app.lawnchair",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported natively via Lawnchair Settings → General → Icon pack."
            ),
            LauncherSpec(
                name = "Lawnchair (Legacy)",
                packageName = "ch.deletescape.lawnchair.plah",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Theme → Icon Pack settings."
            ),
            LauncherSpec(
                name = "Niagara Launcher",
                packageName = "bitpit.launcher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Niagara Settings → Look → Icon pack."
            ),
            LauncherSpec(
                name = "Smart Launcher 6",
                packageName = "ginlemon.flowerfree",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Smart Launcher Settings → Global appearance → Icon appearance.",
                applyAction = "ginlemon.smartlauncher.setGSLTHEME"
            ),
            LauncherSpec(
                name = "Action Launcher",
                packageName = "com.actionlauncher.playstore",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Action Settings → Appearance → Icon pack."
            ),
            LauncherSpec(
                name = "Apex Launcher",
                packageName = "com.anddoes.launcher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Apex Settings → Theme settings."
            ),
            LauncherSpec(
                name = "ADW Launcher",
                packageName = "org.adw.launcher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via ADW Settings → Themes."
            ),
            LauncherSpec(
                name = "Hyperion Launcher",
                packageName = "projekt.launcher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Hyperion Settings → Iconography."
            ),
            LauncherSpec(
                name = "Kvaesitso",
                packageName = "de.mm20.launcher2.release",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Kvaesitso Settings → Icons."
            ),
            LauncherSpec(
                name = "POCO Launcher",
                packageName = "com.mi.android.globallauncher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via More → Icon packs."
            ),
            LauncherSpec(
                name = "Microsoft Launcher",
                packageName = "com.microsoft.launcher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Theme → Icon pack."
            ),
            LauncherSpec(
                name = "Pear Launcher",
                packageName = "com.pearlauncher.pearlauncher",
                supportLevel = SupportLevel.SUPPORTED,
                note = "Supported via Look & Feel → Icon pack."
            )
        )
        return specs.map { it.copy(isInstalled = isPackageInstalled(pm, it.packageName)) }
    }

    fun isPackageInstalled(pm: PackageManager, pkg: String): Boolean {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(pkg, 0)
            }
            true
        } catch (_: PackageManager.NameNotFoundException) {
            false
        }
    }

    fun tryOpenLauncher(context: Context, spec: LauncherSpec): Boolean {
        // 1. Try known safe public apply intent if available
        if (spec.applyAction != null) {
            val applyIntent = Intent(spec.applyAction).apply {
                setPackage(spec.packageName)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                if (spec.applyExtraKey != null) {
                    putExtra(spec.applyExtraKey, context.packageName)
                }
            }
            try {
                if (applyIntent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(applyIntent)
                    return true
                }
            } catch (_: Exception) {
                // Fall back to launching the launcher app itself
            }
        }
        // 2. Fall back to opening the launcher cleanly
        val launch = context.packageManager.getLaunchIntentForPackage(spec.packageName) ?: return false
        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return try {
            context.startActivity(launch)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun openDisplayOrHomeSettings(context: Context): Boolean {
        val candidates = listOf(
            Intent(Settings.ACTION_DISPLAY_SETTINGS),
            Intent(Settings.ACTION_SETTINGS)
        )
        for (intent in candidates) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try {
                context.startActivity(intent)
                return true
            } catch (_: Exception) {
                // Try next safe system settings intent
            }
        }
        return false
    }
}
