package com.glassicon.pack

import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.IconPackCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.security.MessageDigest

/**
 * Pure JVM validation suite checking icon count (>= 300), zero duplicate assets,
 * unique SHA-256 hashes, search/filter logic, and full parity with appfilter.xml.
 */
class CatalogValidationTest {

    private fun projectRoot(): File {
        val cwd = File(".").canonicalFile
        return if (File(cwd, "src/main/res").isDirectory) cwd.parentFile!! else cwd
    }

    @Test
    fun hasAtLeast300UniqueDrawableAssets() {
        val resDir = File(projectRoot(), "app/src/main/res/drawable-nodpi")
        assertTrue("drawable-nodpi directory must exist at ${resDir.absolutePath}", resDir.isDirectory)

        val icons = resDir.listFiles { f ->
            f.isFile && f.name.startsWith("ic_") && f.name != "ic_launcher_foreground.png" && f.name.endsWith(".png")
        }?.sortedBy { it.name } ?: emptyList()

        assertTrue("Expected at least 300 unique icons, found ${icons.size}", icons.size >= 300)

        val hashes = HashSet<String>(icons.size)
        val md = MessageDigest.getInstance("SHA-256")
        for (file in icons) {
            assertTrue("Icon file ${file.name} is unexpectedly tiny", file.length() > 2048)
            val hash = md.digest(file.readBytes()).joinToString("") { "%02x".format(it) }
            assertTrue("Duplicate PNG hash detected for ${file.name}", hashes.add(hash))
        }
    }

    @Test
    fun appFilterXmlMatchesEveryIconAsset() {
        val root = projectRoot()
        val appFilterFile = File(root, "app/src/main/res/xml/appfilter.xml")
        assertTrue("appfilter.xml must exist", appFilterFile.isFile)
        val text = appFilterFile.readText(Charsets.UTF_8)

        val itemRegex = Regex("""<item\s+component="ComponentInfo\{([^/]+/[^}]+)\}"\s+drawable="([a-z0-9_]+)"\s*/>""")
        val matches = itemRegex.findAll(text).toList()
        assertTrue("appfilter.xml must have >= 300 mappings, found ${matches.size}", matches.size >= 300)

        val drawableDir = File(root, "app/src/main/res/drawable-nodpi")
        val seenDrawables = HashSet<String>()
        for (m in matches) {
            val comp = m.groupValues[1]
            val drawable = m.groupValues[2]
            assertTrue("Invalid component format: $comp", comp.contains("/") && comp.length > 5)
            assertTrue(
                "Missing PNG asset for appfilter drawable '$drawable'",
                File(drawableDir, "$drawable.png").isFile
            )
            seenDrawables.add(drawable)
        }
        assertTrue("Expected >= 300 distinct mapped drawables, found ${seenDrawables.size}", seenDrawables.size >= 300)

        // Ensure plain-text assets/appfilter.xml exists and matches res/xml/appfilter.xml
        val assetsAppFilter = File(root, "app/src/main/assets/appfilter.xml")
        assertTrue("assets/appfilter.xml must exist for OEM & third-party icon-pack parsers", assetsAppFilter.isFile)
        assertEquals("assets/appfilter.xml must stay synced with res/xml/appfilter.xml", text, assetsAppFilter.readText(Charsets.UTF_8))
    }

    @Test
    fun iconEntrySearchMatchesLabelCategoryAndPackage() {
        val entry = IconEntry(
            drawable = "ic_whatsapp",
            label = "WhatsApp",
            category = "Communication",
            keywords = "chat voice meta message",
            accentHex = "#25D366",
            secondaryHex = "#10B981",
            components = listOf("com.whatsapp/com.whatsapp.Main")
        )
        assertTrue(entry.matches(""))
        assertTrue(entry.matches("whats"))
        assertTrue(entry.matches("META"))
        assertTrue(entry.matches("communication"))
        assertTrue(entry.matches("com.whatsapp"))
        assertFalse(entry.matches("spotify"))
    }

    @Test
    fun catalogCountsCategoriesProperly() {
        val catalog = IconPackCatalog(
            packName = "GlAsSiCoN",
            version = "1.0.0",
            targetDevice = "Vivo V70 Elite (V2548)",
            iconSizePx = 256,
            icons = listOf(
                IconEntry("ic_a", "A", "System", "", "#000000", "#FFFFFF", listOf("a/A")),
                IconEntry("ic_b", "B", "System", "", "#000000", "#FFFFFF", listOf("b/B")),
                IconEntry("ic_c", "C", "Social", "", "#000000", "#FFFFFF", listOf("c/C"))
            )
        )
        assertEquals(listOf("System", "Social"), catalog.categories)
        assertEquals(2, catalog.categoryCounts["System"])
        assertEquals(1, catalog.categoryCounts["Social"])
    }
}
