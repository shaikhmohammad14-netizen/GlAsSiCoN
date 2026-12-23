package com.glassicon.pack.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.IconPackCatalog
import com.glassicon.pack.model.PreviewShape
import com.glassicon.pack.model.ThemeMode
import com.glassicon.pack.ui.components.GlassCard
import com.glassicon.pack.ui.components.GlassIconImage
import com.glassicon.pack.ui.components.StatBadge
import com.glassicon.pack.ui.components.ThemeModeToggle
import com.glassicon.pack.ui.theme.LocalGlassPalette

@Composable
fun HomeScreen(
    catalog: IconPackCatalog,
    themeMode: ThemeMode,
    previewShape: PreviewShape,
    favoriteCount: Int,
    onThemeModeChange: (ThemeMode) -> Unit,
    onPreviewShapeChange: (PreviewShape) -> Unit,
    onIconClick: (IconEntry) -> Unit,
    onOpenGallery: () -> Unit,
    onOpenApply: () -> Unit,
    onSelectCategory: (String) -> Unit
) {
    val palette = LocalGlassPalette.current
    val featured = remember(catalog) {
        val picks = listOf(
            "ic_files", "ic_gallery", "ic_calendar", "ic_messages",
            "ic_mail", "ic_maps", "ic_weather", "ic_camera",
            "ic_wallet", "ic_spotify", "ic_gemini", "ic_bitwarden"
        )
        picks.mapNotNull { id -> catalog.icons.firstOrNull { it.drawable == id } }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header + Theme Mode Switcher
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "GlAsSiCoN",
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold,
                        color = palette.textPrimary
                    )
                    Text(
                        text = "Frosted 3D Glass • OriginOS 7 Ready",
                        fontSize = 12.sp,
                        color = palette.textSecondary
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            ThemeModeToggle(
                current = themeMode,
                onSelect = onThemeModeChange
            )
        }

        // Hero Frosted Glass Showcase Card
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 30.dp) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = palette.accent,
                                    modifier = Modifier.padding(end = 6.dp)
                                )
                                Text(
                                    text = "MILKY FROSTED GLASS",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.accent,
                                    letterSpacing = 0.8.sp
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Soft 3D organic silhouettes crafted for Vivo V70 Elite.",
                                fontSize = 18.sp,
                                lineHeight = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = palette.textPrimary
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        GlassIconImage(
                            drawableName = "ic_launcher_foreground",
                            contentDescription = "GlAsSiCoN",
                            size = 68.dp
                        )
                    }

                    Spacer(Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatBadge("${catalog.icons.size}", "Icons", Modifier.weight(1f))
                        StatBadge("${catalog.categories.size}", "Categories", Modifier.weight(1f))
                        StatBadge("$favoriteCount", "Favorites", Modifier.weight(1f))
                    }

                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onOpenApply,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.chipSelected,
                                contentColor = palette.chipSelectedText
                            )
                        ) {
                            Text("Apply Guide", fontWeight = FontWeight.SemiBold)
                        }
                        Button(
                            onClick = onOpenGallery,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.accentSoft,
                                contentColor = palette.accent
                            )
                        ) {
                            Text("Browse All", fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    }
                }
            }
        }

        // Featured Frosted Icons Strip
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Signature Collection",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.textPrimary
                )
                Text(
                    text = "See all →",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = palette.accent,
                    modifier = Modifier.clickable { onOpenGallery() }
                )
            }
            Spacer(Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(featured, key = { it.drawable }) { entry ->
                    GlassCard(
                        modifier = Modifier
                            .width(100.dp)
                            .clickable { onIconClick(entry) },
                        cornerRadius = 22.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            GlassIconImage(
                                drawableName = entry.drawable,
                                contentDescription = entry.label,
                                size = 62.dp,
                                previewShape = previewShape
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = entry.label,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Interactive Icon Shape Preview
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Icon Shape Preview",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textPrimary
                    )
                    Text(
                        text = "Actual icon files stay pure free-form organic glass without containers.",
                        fontSize = 12.sp,
                        color = palette.textSecondary
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PreviewShape.entries.forEach { shape ->
                            FilterChip(
                                selected = previewShape == shape,
                                onClick = { onPreviewShapeChange(shape) },
                                label = { Text(shape.label, fontSize = 12.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = palette.chipSelected,
                                    selectedLabelColor = palette.chipSelectedText
                                )
                            )
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        featured.take(4).forEach { entry ->
                            GlassIconImage(
                                drawableName = entry.drawable,
                                contentDescription = entry.label,
                                size = 60.dp,
                                previewShape = previewShape,
                                modifier = Modifier.clickable { onIconClick(entry) }
                            )
                        }
                    }
                }
            }
        }

        // Categories Overview
        item {
            Text(
                text = "13 Curated Categories",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.textPrimary
            )
            Spacer(Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                catalog.categories.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { cat ->
                            val count = catalog.categoryCounts[cat] ?: 0
                            val sampleIcon = catalog.icons.firstOrNull { it.category == cat }
                            GlassCard(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onSelectCategory(cat) },
                                cornerRadius = 20.dp
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (sampleIcon != null) {
                                        GlassIconImage(
                                            drawableName = sampleIcon.drawable,
                                            contentDescription = cat,
                                            size = 42.dp
                                        )
                                        Spacer(Modifier.width(10.dp))
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = cat,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = palette.textPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "$count icons",
                                            fontSize = 11.sp,
                                            color = palette.textSecondary
                                        )
                                    }
                                }
                            }
                        }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
