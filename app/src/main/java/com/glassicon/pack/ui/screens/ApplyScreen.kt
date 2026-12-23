package com.glassicon.pack.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.data.LauncherHelper
import com.glassicon.pack.ui.components.GlassCard
import com.glassicon.pack.ui.theme.LocalGlassPalette

@Composable
fun ApplyScreen() {
    val context = LocalContext.current
    val palette = LocalGlassPalette.current
    val launchers = remember { LauncherHelper.getSupportedLaunchers(context) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 108.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Apply & Compatibility",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = palette.textPrimary
            )
            Text(
                text = "Honest integration guide — no fake one-tap claims.",
                fontSize = 12.sp,
                color = palette.textSecondary
            )
        }

        // Vivo OriginOS 7 honest status card
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(0x2810B981))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "VIVO V70 ELITE • V2548",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF059669)
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "OriginOS 7 / Android 17",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = palette.textSecondary
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Native System Settings Path",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = palette.textPrimary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "OriginOS 7 added native third-party APK icon pack selection inside system settings on updated builds. Vivo does not expose a documented public intent for apps to silently apply themselves, so GlAsSiCoN opens Settings honestly instead of claiming direct auto-apply.",
                        fontSize = 13.sp,
                        lineHeight = 19.sp,
                        color = palette.textSecondary
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "1. Open Settings\n2. Go to Home screen, lock screen & wallpaper → Icons\n3. Choose GlAsSiCoN from your installed third-party packs\n4. Apply (or use any supported launcher below if your regional build lacks the toggle)",
                        fontSize = 12.sp,
                        lineHeight = 19.sp,
                        color = palette.textPrimary
                    )
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = {
                            if (!LauncherHelper.openDisplayOrHomeSettings(context)) {
                                Toast.makeText(context, "Open Settings manually", Toast.LENGTH_SHORT).show()
                            }
                        },
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = palette.chipSelected,
                            contentColor = palette.chipSelectedText
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Settings, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Open System Settings", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // Legacy OriginOS 6 note
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "OriginOS 6 or Earlier / FuntouchOS Note",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textPrimary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Older Vivo stock launchers do not parse standard appfilter.xml APK packs. Use a supported third-party launcher such as Nova, Lawnchair, Niagara, or Smart Launcher 6.",
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        color = palette.textSecondary
                    )
                }
            }
        }

        item {
            Text(
                text = "Supported Third-Party Launchers",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.textPrimary
            )
        }

        items(launchers, key = { it.packageName }) { spec ->
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = spec.isInstalled) {
                        if (!LauncherHelper.tryOpenLauncher(context, spec)) {
                            Toast.makeText(
                                context,
                                "Open ${spec.name} settings to pick GlAsSiCoN",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },
                cornerRadius = 20.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = spec.name,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.textPrimary
                            )
                            if (spec.isInstalled) {
                                Spacer(Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Installed",
                                    tint = Color(0xFF10B981)
                                )
                            }
                        }
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = spec.note,
                            fontSize = 12.sp,
                            color = palette.textSecondary
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    if (spec.isInstalled) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = "Open launcher",
                            tint = palette.accent
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (palette.isDark) Color(0x28FFFFFF) else Color(0x88E5EAF6))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("Not installed", fontSize = 10.sp, color = palette.textSecondary)
                        }
                    }
                }
            }
        }
    }
}
