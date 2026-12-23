package com.glassicon.pack.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.BuildConfig
import com.glassicon.pack.model.IconPackCatalog
import com.glassicon.pack.ui.components.GlassCard
import com.glassicon.pack.ui.theme.LocalGlassPalette

@Composable
fun AboutScreen(catalog: IconPackCatalog) {
    val palette = LocalGlassPalette.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 108.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "About GlAsSiCoN",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = palette.textPrimary
            )
            Text(
                text = "Pure icon-pack app — not a launcher.",
                fontSize = 12.sp,
                color = palette.textSecondary
            )
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    InfoRow("Pack Name", catalog.packName)
                    InfoRow("Version", "${BuildConfig.VERSION_NAME} (code ${BuildConfig.VERSION_CODE})")
                    InfoRow("Target Device", "Vivo V70 Elite (V2548)")
                    InfoRow("Target OS", "Android 17 (API 37) / OriginOS 7")
                    InfoRow("Min OS", "Android 8.0 (API 26)")
                    InfoRow("Unique Icons", "${catalog.icons.size} assets (${catalog.iconSizePx}×${catalog.iconSizePx} PNG)")
                    InfoRow("Categories", "${catalog.categories.size} curated groups")
                    InfoRow("Asset Pipeline", "2.5D SDF PBR Frosted Glass Renderer")
                }
            }
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Privacy & Design Pledge",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textPrimary
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "• Zero internet permission — 100% offline browsing\n" +
                            "• Zero ads, zero analytics, zero telemetry, zero billing\n" +
                            "• Zero storage, contacts, location, or QUERY_ALL_PACKAGES permissions\n" +
                            "• Zero rounded-square container tiles — pure organic overlapping glass\n" +
                            "• Includes standard appfilter.xml, drawable.xml, appmap.xml, theme_resources.xml & icon_pack.xml",
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = palette.textSecondary
                    )
                }
            }
        }

        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Optical Craft",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textPrimary
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Every icon is synthesized from analytical Signed Distance Fields (SDF) with 3D pillow inflation normals, multi-pass Gaussian backdrop diffusion, Snell-style refraction with subtle chromatic rim dispersion, milky translucent frost tint, crisp Fresnel edge highlights, and grounded studio shadows so it looks luminous on both light and dark wallpapers.",
                        fontSize = 13.sp,
                        lineHeight = 19.sp,
                        color = palette.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    val palette = LocalGlassPalette.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 13.sp, color = palette.textSecondary)
        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = palette.textPrimary
        )
    }
}
