package com.glassicon.pack.data

import android.content.Context
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Memory-safe LRU ImageBitmap cache for smooth 120Hz offline browsing across 324+ icons.
 */
object IconBitmapCache {

    private val maxKb = (Runtime.getRuntime().maxMemory() / 1024L).toInt()
    private val cacheKb = (maxKb / 6).coerceIn(16 * 1024, 64 * 1024)

    private val lru = object : LruCache<String, ImageBitmap>(cacheKb) {
        override fun sizeOf(key: String, value: ImageBitmap): Int {
            return (value.width * value.height * 4) / 1024
        }
    }

    private val idCache = HashMap<String, Int>(512)

    fun peek(drawableName: String): ImageBitmap? = lru.get(drawableName)

    fun resolveResId(context: Context, drawableName: String): Int {
        synchronized(idCache) {
            idCache[drawableName]?.let { return it }
            val id = context.resources.getIdentifier(drawableName, "drawable", context.packageName)
            if (id != 0) idCache[drawableName] = id
            return id
        }
    }

    suspend fun load(context: Context, drawableName: String): ImageBitmap? {
        lru.get(drawableName)?.let { return it }
        return withContext(Dispatchers.IO) {
            val resId = resolveResId(context, drawableName)
            if (resId == 0) return@withContext null
            val opts = BitmapFactory.Options().apply {
                inPreferredConfig = android.graphics.Bitmap.Config.ARGB_8888
            }
            val bmp = BitmapFactory.decodeResource(context.resources, resId, opts)
                ?: return@withContext null
            val img = bmp.asImageBitmap()
            lru.put(drawableName, img)
            img
        }
    }
}
