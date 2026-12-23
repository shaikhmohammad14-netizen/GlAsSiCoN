package com.glassicon.pack

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.data.IconRepository
import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.PreviewShape
import com.glassicon.pack.model.ThemeMode
import com.glassicon.pack.ui.components.GlassBackdrop
import com.glassicon.pack.ui.screens.AboutScreen
import com.glassicon.pack.ui.screens.ApplyScreen
import com.glassicon.pack.ui.screens.GalleryScreen
import com.glassicon.pack.ui.screens.HomeScreen
import com.glassicon.pack.ui.screens.IconPreviewSheet
import com.glassicon.pack.ui.theme.GlAsSiCoNTheme
import com.glassicon.pack.ui.theme.LocalGlassPalette

private enum class DashTab(val label: String, val icon: ImageVector) {
    HOME("Home", Icons.Rounded.AutoAwesome),
    GALLERY("Gallery", Icons.Rounded.GridView),
    APPLY("Apply", Icons.Rounded.CheckCircle),
    ABOUT("About", Icons.Rounded.Info)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = IconRepository(applicationContext)
        val catalog = repository.loadCatalog()

        setContent {
            var themeMode by remember { mutableStateOf(repository.getThemeMode()) }
            var favorites by remember { mutableStateOf(repository.getFavorites()) }
            var previewShape by rememberSaveable { mutableStateOf(PreviewShape.FREEFORM) }
            var currentTab by rememberSaveable { mutableStateOf(DashTab.HOME) }
            var searchQuery by rememberSaveable { mutableStateOf("") }
            var selectedCategory by rememberSaveable { mutableStateOf("All") }
            var favoritesOnly by rememberSaveable { mutableStateOf(false) }
            var previewIcon by remember { mutableStateOf<IconEntry?>(null) }

            DisposableEffect(themeMode) {
                val isDark = themeMode == ThemeMode.DARK
                enableEdgeToEdge(
                    statusBarStyle = if (isDark) {
                        SystemBarStyle.dark(Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    },
                    navigationBarStyle = if (isDark) {
                        SystemBarStyle.dark(Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    }
                )
                onDispose {}
            }

            GlAsSiCoNTheme(mode = themeMode) {
                GlassBackdrop {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.safeDrawing)
                    ) {
                        when (currentTab) {
                            DashTab.HOME -> HomeScreen(
                                catalog = catalog,
                                themeMode = themeMode,
                                previewShape = previewShape,
                                favoriteCount = favorites.size,
                                onThemeModeChange = {
                                    themeMode = it
                                    repository.saveThemeMode(it)
                                },
                                onPreviewShapeChange = { previewShape = it },
                                onIconClick = { previewIcon = it },
                                onOpenGallery = { currentTab = DashTab.GALLERY },
                                onOpenApply = { currentTab = DashTab.APPLY },
                                onSelectCategory = { cat ->
                                    selectedCategory = cat
                                    favoritesOnly = false
                                    currentTab = DashTab.GALLERY
                                }
                            )
                            DashTab.GALLERY -> GalleryScreen(
                                catalog = catalog,
                                query = searchQuery,
                                selectedCategory = selectedCategory,
                                favorites = favorites,
                                favoritesOnly = favoritesOnly,
                                previewShape = previewShape,
                                onQueryChange = { searchQuery = it },
                                onCategoryChange = { selectedCategory = it },
                                onToggleFavoritesOnly = { favoritesOnly = !favoritesOnly },
                                onIconClick = { previewIcon = it }
                            )
                            DashTab.APPLY -> ApplyScreen()
                            DashTab.ABOUT -> AboutScreen(catalog = catalog)
                        }

                        // Floating frosted-glass bottom navigation bar
                        GlassBottomNav(
                            current = currentTab,
                            onSelect = { currentTab = it },
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(horizontal = 20.dp, vertical = 14.dp)
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        )

                        previewIcon?.let { entry ->
                            IconPreviewSheet(
                                entry = entry,
                                isFavorite = favorites.contains(entry.drawable),
                                initialMode = themeMode,
                                initialShape = previewShape,
                                onToggleFavorite = {
                                    favorites = repository.toggleFavorite(entry.drawable)
                                },
                                onDismiss = { previewIcon = null }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GlassBottomNav(
    current: DashTab,
    onSelect: (DashTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalGlassPalette.current
    val shape = RoundedCornerShape(30.dp)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(16.dp, shape = shape),
        shape = shape,
        color = palette.navFill,
        border = BorderStroke(1.dp, palette.cardBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DashTab.entries.forEach { tab ->
                val selected = tab == current
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(22.dp))
                        .background(if (selected) palette.accentSoft else androidx.compose.ui.graphics.Color.Transparent)
                        .clickable { onSelect(tab) }
                        .padding(horizontal = 16.dp, vertical = 7.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.label,
                        tint = if (selected) palette.accent else palette.textSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = tab.label,
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (selected) palette.accent else palette.textSecondary
                    )
                }
            }
        }
    }
}
