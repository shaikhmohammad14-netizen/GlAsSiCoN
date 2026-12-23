package com.glassicon.pack

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.glassicon.pack.data.IconBitmapCache
import com.glassicon.pack.data.IconRepository
import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.PreviewShape
import com.glassicon.pack.ui.components.GlassBackdrop
import com.glassicon.pack.ui.screens.GalleryScreen
import com.glassicon.pack.ui.theme.GlAsSiCoNTheme

/**
 * Genuine Android icon-picker activity invoked by third-party launchers
 * (Nova, ADW, Apex, Lawnchair, Solo, OnePlus, etc.) when customizing an individual app icon.
 */
class IconPickerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = IconRepository(applicationContext)
        val catalog = repository.loadCatalog()
        val themeMode = repository.getThemeMode()

        setContent {
            var query by remember { mutableStateOf("") }
            var selectedCategory by remember { mutableStateOf("All") }
            val favorites = remember { repository.getFavorites() }

            GlAsSiCoNTheme(mode = themeMode) {
                GlassBackdrop {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.safeDrawing)
                    ) {
                        GalleryScreen(
                            catalog = catalog,
                            query = query,
                            selectedCategory = selectedCategory,
                            favorites = favorites,
                            favoritesOnly = false,
                            previewShape = PreviewShape.FREEFORM,
                            onQueryChange = { query = it },
                            onCategoryChange = { selectedCategory = it },
                            onToggleFavoritesOnly = {},
                            onIconClick = { entry -> returnSelectedIcon(entry) }
                        )
                    }
                }
            }
        }
    }

    private fun returnSelectedIcon(entry: IconEntry) {
        val resId = IconBitmapCache.resolveResId(this, entry.drawable)
        if (resId == 0) {
            setResult(Activity.RESULT_CANCELED)
            finish()
            return
        }
        val uri = Uri.parse("android.resource://$packageName/$resId")
        val action = intent?.action ?: ""
        val result = Intent()
        if (action == Intent.ACTION_GET_CONTENT || action == Intent.ACTION_PICK) {
            result.data = uri
            result.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        } else {
            val bmp = BitmapFactory.decodeResource(resources, resId)
            val scaled = if (bmp != null && (bmp.width > 192 || bmp.height > 192)) {
                Bitmap.createScaledBitmap(bmp, 192, 192, true)
            } else {
                bmp
            }
            if (scaled != null) {
                result.putExtra("icon", scaled)
            }
            result.putExtra(Intent.EXTRA_SHORTCUT_ICON_RESOURCE, Intent.ShortcutIconResource.fromContext(this, resId))
            result.data = uri
        }
        setResult(Activity.RESULT_OK, result)
        finish()
    }
}
