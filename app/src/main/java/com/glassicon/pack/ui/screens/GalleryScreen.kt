package com.glassicon.pack.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.IconPackCatalog
import com.glassicon.pack.model.PreviewShape
import com.glassicon.pack.ui.components.GlassCard
import com.glassicon.pack.ui.components.GlassIconImage
import com.glassicon.pack.ui.theme.LocalGlassPalette

@Composable
fun GalleryScreen(
    catalog: IconPackCatalog,
    query: String,
    selectedCategory: String,
    favorites: Set<String>,
    favoritesOnly: Boolean,
    previewShape: PreviewShape,
    onQueryChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onToggleFavoritesOnly: () -> Unit,
    onIconClick: (IconEntry) -> Unit
) {
    val palette = LocalGlassPalette.current
    val filtered = remember(catalog, query, selectedCategory, favorites, favoritesOnly) {
        catalog.icons.filter { entry ->
            val catOk = selectedCategory == "All" || entry.category == selectedCategory
            val favOk = !favoritesOnly || favorites.contains(entry.drawable)
            catOk && favOk && entry.matches(query)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 12.dp)
    ) {
        // Header row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Icon Gallery",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = palette.textPrimary
                )
                Text(
                    text = "${filtered.size} of ${catalog.icons.size} icons • 100% offline",
                    fontSize = 12.sp,
                    color = palette.textSecondary
                )
            }
            IconButton(onClick = onToggleFavoritesOnly) {
                Icon(
                    imageVector = if (favoritesOnly) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                    contentDescription = "Favorites only",
                    tint = if (favoritesOnly) Color(0xFFEC4899) else palette.textSecondary
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        // Search input
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("Search apps, packages, categories…", fontSize = 13.sp) },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(22.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = palette.cardFill,
                unfocusedContainerColor = palette.cardFill,
                focusedBorderColor = palette.accent,
                unfocusedBorderColor = palette.cardBorder,
                focusedTextColor = palette.textPrimary,
                unfocusedTextColor = palette.textPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
        )

        Spacer(Modifier.height(10.dp))

        // Horizontal category chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val allCats = remember(catalog) { listOf("All") + catalog.categories }
            allCats.forEach { cat ->
                val selected = selectedCategory == cat
                FilterChip(
                    selected = selected,
                    onClick = { onCategoryChange(cat) },
                    label = {
                        val suffix = if (cat == "All") "" else " ${catalog.categoryCounts[cat] ?: 0}"
                        Text("$cat$suffix", fontSize = 12.sp)
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = palette.chipSelected,
                        selectedLabelColor = palette.chipSelectedText,
                        containerColor = palette.chipUnselected,
                        labelColor = palette.textPrimary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = palette.cardBorder
                    )
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        if (filtered.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                GlassCard(cornerRadius = 24.dp) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No matching icons",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.textPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (favoritesOnly) "Tap the heart on any icon to save it here."
                            else "Try clearing your search or switching category.",
                            fontSize = 13.sp,
                            color = palette.textSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 86.dp),
                contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 108.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.drawable }) { entry ->
                    val isFav = favorites.contains(entry.drawable)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onIconClick(entry) },
                        shape = RoundedCornerShape(20.dp),
                        color = palette.cardFill,
                        border = BorderStroke(1.dp, palette.cardBorder)
                    ) {
                        Box {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 10.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                GlassIconImage(
                                    drawableName = entry.drawable,
                                    contentDescription = entry.label,
                                    size = 58.dp,
                                    previewShape = previewShape
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = entry.label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                            }
                            if (isFav) {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = Color(0xFFEC4899),
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(6.dp)
                                        .size(13.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
