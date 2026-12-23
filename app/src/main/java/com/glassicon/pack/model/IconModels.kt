package com.glassicon.pack.model

/**
 * Dashboard visual mode requested by the user:
 *  - LIGHT: Soft milky studio off-white matching reference images 1–5
 *  - DARK: Deep obsidian slate matching reference images 6–7
 *  - AMBIENT: Pastel aurora mesh gradient backdrop
 */
enum class ThemeMode(val label: String) {
    LIGHT("Light"),
    DARK("Dark"),
    AMBIENT("Ambient")
}

/**
 * Interactive icon shape preview masks (display-only previews;
 * actual icon pack assets remain pure free-form organic silhouettes).
 */
enum class PreviewShape(val label: String) {
    FREEFORM("Freeform"),
    CIRCLE("Circle"),
    SQUIRCLE("Squircle"),
    ROUNDED("Rounded"),
    TEARDROP("Teardrop")
}

data class IconEntry(
    val drawable: String,
    val label: String,
    val category: String,
    val keywords: String,
    val accentHex: String,
    val secondaryHex: String,
    val components: List<String>
) {
    fun matches(query: String): Boolean {
        if (query.isBlank()) return true
        val q = query.trim().lowercase()
        return label.lowercase().contains(q) ||
            category.lowercase().contains(q) ||
            drawable.lowercase().contains(q) ||
            keywords.lowercase().contains(q) ||
            components.any { it.lowercase().contains(q) }
    }
}

data class IconPackCatalog(
    val packName: String,
    val version: String,
    val targetDevice: String,
    val iconSizePx: Int,
    val icons: List<IconEntry>
) {
    val categories: List<String> by lazy {
        icons.map { it.category }.distinct()
    }

    val categoryCounts: Map<String, Int> by lazy {
        icons.groupingBy { it.category }.eachCount()
    }
}

data class LauncherSpec(
    val name: String,
    val packageName: String,
    val supportLevel: SupportLevel,
    val note: String,
    val applyAction: String? = null,
    val applyExtraKey: String? = null,
    val isInstalled: Boolean = false
)

enum class SupportLevel(val badge: String) {
    NATIVE_SETTINGS("Native Settings"),
    SUPPORTED("Supported"),
    PARTIAL("Legacy / Partial"),
    INFO("Info")
}
