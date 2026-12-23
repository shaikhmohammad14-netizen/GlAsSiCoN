package com.glassicon.pack.data

import android.content.Context
import com.glassicon.pack.R
import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.IconPackCatalog
import com.glassicon.pack.model.ThemeMode
import org.json.JSONObject

/**
 * Fully offline catalog & preferences repository.
 * Reads bundled res/raw/icons_catalog.json generated alongside appfilter.xml.
 */
class IconRepository(private val context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    @Volatile
    private var cachedCatalog: IconPackCatalog? = null

    fun loadCatalog(): IconPackCatalog {
        cachedCatalog?.let { return it }
        val jsonText = context.resources.openRawResource(R.raw.icons_catalog)
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }
        val parsed = parseCatalogJson(jsonText)
        cachedCatalog = parsed
        return parsed
    }

    fun getThemeMode(): ThemeMode {
        val raw = prefs.getString(KEY_THEME_MODE, ThemeMode.LIGHT.name) ?: ThemeMode.LIGHT.name
        return ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.LIGHT
    }

    fun saveThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()
    }

    fun getFavorites(): Set<String> {
        return prefs.getStringSet(KEY_FAVORITES, emptySet())?.toSet() ?: emptySet()
    }

    fun toggleFavorite(drawable: String): Set<String> {
        val current = getFavorites().toMutableSet()
        if (!current.add(drawable)) {
            current.remove(drawable)
        }
        prefs.edit().putStringSet(KEY_FAVORITES, current).apply()
        return current
    }

    companion object {
        private const val PREFS_NAME = "glassicon_prefs"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_FAVORITES = "favorite_icons"

        /** Pure JVM parsing helper so unit tests can verify catalog structure without Robolectric. */
        fun parseCatalogJson(jsonText: String): IconPackCatalog {
            val root = JSONObject(jsonText)
            val arr = root.getJSONArray("icons")
            val entries = ArrayList<IconEntry>(arr.length())
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val compArr = obj.getJSONArray("components")
                val comps = ArrayList<String>(compArr.length())
                for (j in 0 until compArr.length()) {
                    comps.add(compArr.getString(j))
                }
                entries.add(
                    IconEntry(
                        drawable = obj.getString("drawable"),
                        label = obj.getString("label"),
                        category = obj.getString("category"),
                        keywords = obj.optString("keywords", ""),
                        accentHex = obj.optString("accentHex", "#60A5FA"),
                        secondaryHex = obj.optString("secondaryHex", "#A855F7"),
                        components = comps
                    )
                )
            }
            return IconPackCatalog(
                packName = root.optString("packName", "GlAsSiCoN"),
                version = root.optString("version", "1.0.0"),
                targetDevice = root.optString("targetDevice", "Vivo V70 Elite (V2548)"),
                iconSizePx = root.optInt("iconSizePx", 256),
                icons = entries
            )
        }
    }
}
