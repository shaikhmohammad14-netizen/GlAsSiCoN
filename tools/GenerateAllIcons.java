import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;

/**
 * Parallel Asset Pipeline for GlAsSiCoN.
 * Renders 324+ unique 256x256 frosted-glass 3D transparent RGBA PNGs,
 * generates GlAsSiCoN's own launcher icons, emits all verified Android icon-pack
 * XML/JSON metadata files from a single source of truth, and validates uniqueness.
 */
public final class GenerateAllIcons {

    private static final int ICON_SIZE = 256;

    public static void main(String[] args) throws Exception {
        File projectRoot = new File(args.length > 0 ? args[0] : ".");
        File resDir = new File(projectRoot, "app/src/main/res");
        File assetsDir = new File(projectRoot, "app/src/main/assets");
        File drawableDir = new File(resDir, "drawable-nodpi");
        File xmlDir = new File(resDir, "xml");
        File valuesDir = new File(resDir, "values");
        File rawDir = new File(resDir, "raw");
        assetsDir.mkdirs();
        drawableDir.mkdirs();
        xmlDir.mkdirs();
        valuesDir.mkdirs();
        rawDir.mkdirs();

        List<IconCatalog.Entry> entries = IconCatalog.all();
        System.out.println("Loaded " + entries.size() + " catalog entries.");

        // Check unique drawable names up front
        Set<String> seenNames = new LinkedHashSet<>();
        for (IconCatalog.Entry e : entries) {
            if (!seenNames.add(e.drawable)) {
                throw new IllegalStateException("Duplicate drawable name: " + e.drawable);
            }
            if (!e.drawable.matches("[a-z][a-z0-9_]*")) {
                throw new IllegalStateException("Invalid Android resource name: " + e.drawable);
            }
        }

        // Parallel rendering across CPU cores
        int threads = Math.max(2, Runtime.getRuntime().availableProcessors());
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        long t0 = System.currentTimeMillis();
        AtomicInteger done = new AtomicInteger(0);
        Map<String, String> shaMap = new ConcurrentHashMap<>();
        Map<String, BufferedImage> previewCache = new ConcurrentHashMap<>();
        Set<String> previewSet = new HashSet<>(Arrays.asList(
            "ic_whatsapp", "ic_telegram", "ic_instagram", "ic_youtube",
            "ic_spotify", "ic_chrome", "ic_gmail", "ic_google_maps",
            "ic_gemini", "ic_github", "ic_netflix", "ic_lightroom",
            "ic_amazon", "ic_phonepe", "ic_uber", "ic_steam",
            "ic_bitwarden", "ic_firefox", "ic_discord", "ic_notion",
            "ic_calendar", "ic_weather", "ic_camera", "ic_piggybank"
        ));

        List<Future<Void>> futures = new ArrayList<>();
        for (int i = 0; i < entries.size(); i++) {
            final int idx = i;
            final IconCatalog.Entry entry = entries.get(i);
            futures.add(pool.submit(() -> {
                GlassIconEngine.IconSpec spec = buildSpec(entry, idx);
                BufferedImage img = GlassIconEngine.render(spec, ICON_SIZE);
                File out = new File(drawableDir, entry.drawable + ".png");
                GlassIconEngine.savePng(img, out);

                byte[] bytes = Files.readAllBytes(out.toPath());
                String sha = sha256(bytes);
                shaMap.put(entry.drawable, sha);
                if (previewSet.contains(entry.drawable)) {
                    previewCache.put(entry.drawable, img);
                }

                int c = done.incrementAndGet();
                if (c % 50 == 0 || c == entries.size()) {
                    System.out.println("Progress: " + c + " / " + entries.size() + " (" + (System.currentTimeMillis() - t0) + " ms)");
                }
                return null;
            }));
        }

        for (Future<Void> f : futures) f.get();
        pool.shutdown();

        long dt = System.currentTimeMillis() - t0;
        System.out.println("Rendered " + entries.size() + " icons in " + dt + " ms using " + threads + " threads.");

        // Validate zero duplicate SHA-256 hashes!
        Map<String, String> byHash = new HashMap<>();
        int dupes = 0;
        for (Map.Entry<String, String> e : shaMap.entrySet()) {
            String prev = byHash.put(e.getValue(), e.getKey());
            if (prev != null) {
                System.err.println("DUPLICATE HASH: " + e.getKey() + " == " + prev);
                dupes++;
            }
        }
        if (dupes > 0) throw new IllegalStateException("Found " + dupes + " duplicate icon PNG hashes!");
        System.out.println("Uniqueness check PASSED: " + shaMap.size() + " unique SHA-256 hashes.");

        // Generate GlAsSiCoN's own launcher icons
        generateAppLauncherIcons(resDir);

        // Generate XML & JSON metadata files from single source of truth
        // Write to BOTH res/xml/ (compiled binary XML) AND assets/ (plain UTF-8 XML)
        // because OriginOS 7, OxygenOS, ColorOS, Icon Pack Studio, Lawnchair & CandyBar
        // parsers differ on which location they open.
        File appFilterXml = new File(xmlDir, "appfilter.xml");
        File drawableXml = new File(xmlDir, "drawable.xml");
        File themeResourcesXml = new File(xmlDir, "theme_resources.xml");
        File appMapXml = new File(xmlDir, "appmap.xml");
        File themeInfoXml = new File(xmlDir, "themeinfo.xml");

        writeAppFilterXml(entries, appFilterXml);
        writeDrawableXml(entries, drawableXml);
        writeThemeResourcesXml(entries, themeResourcesXml);
        writeAppMapXml(entries, appMapXml);
        writeThemeInfoXml(entries, themeInfoXml);
        writeIconPackValuesXml(entries, new File(valuesDir, "icon_pack.xml"));
        writeCatalogJson(entries, new File(rawDir, "icons_catalog.json"));

        // Mirror plain-text XMLs into assets/ and res/xml/ aliases
        Files.copy(appFilterXml.toPath(), new File(assetsDir, "appfilter.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(appFilterXml.toPath(), new File(xmlDir, "app_filter.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(drawableXml.toPath(), new File(assetsDir, "drawable.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(drawableXml.toPath(), new File(assetsDir, "icon_pack.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(drawableXml.toPath(), new File(xmlDir, "icon_pack.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(themeResourcesXml.toPath(), new File(assetsDir, "theme_resources.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(appMapXml.toPath(), new File(assetsDir, "appmap.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(themeInfoXml.toPath(), new File(assetsDir, "themeinfo.xml").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        // Save 24-icon diverse showcase sheets for visual QA
        File showcaseDir = new File(projectRoot, "samples");
        showcaseDir.mkdirs();
        List<String> order = Arrays.asList(
            "ic_whatsapp", "ic_telegram", "ic_instagram", "ic_youtube", "ic_spotify", "ic_chrome",
            "ic_gmail", "ic_google_maps", "ic_gemini", "ic_github", "ic_netflix", "ic_lightroom",
            "ic_amazon", "ic_phonepe", "ic_uber", "ic_steam", "ic_bitwarden", "ic_firefox",
            "ic_discord", "ic_notion", "ic_calendar", "ic_weather", "ic_camera", "ic_piggybank"
        );
        writeShowcase(previewCache, order, new File(showcaseDir, "showcase_24_light.png"), false);
        writeShowcase(previewCache, order, new File(showcaseDir, "showcase_24_dark.png"), true);
        System.out.println("All metadata & showcases written successfully.");
    }

    private static GlassIconEngine.IconSpec buildSpec(IconCatalog.Entry e, int index) {
        GlassIconEngine.IconSpec s = new GlassIconEngine.IconSpec().seed(1000L + index * 97L + e.variant * 31L);
        int a = e.colorA;
        int b = e.colorB;
        int milkTint = mixHex(a, 0xF5F7FC, 0.78f);
        // Subtle per-index variation ensures even same-archetype icons feel hand-crafted & unique
        float dx = ((index % 5) - 2) * 0.012f;
        float dy = (((index / 5) % 3) - 1) * 0.010f;
        float tilt = ((index % 7) - 3) * 2.2f + (e.variant * 3.5f);
        float sc = 0.98f + ((index % 4) * 0.012f);

        switch (e.archetype) {
            case "folder":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdFolderBack(x, y, 0.08f + dx, -0.04f + dy, 0.56f * sc, 0.44f * sc), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.06f, 0.14f, 0.56f * sc, 0.36f * sc, 0.10f), milkTint, 0.72f, 1.0f));
                break;

            case "folder_alt":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdFolderBack(x, y, -0.06f + dx, -0.06f + dy, 0.55f * sc, 0.45f * sc), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.04f, 0.14f, 0.55f * sc, 0.35f * sc, 0.11f), milkTint, 0.70f, 1.02f));
                break;

            case "mountain_sun":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.02f + dx, -0.40f + dy, 0.19f), mixHex(a, 0xFFE066, 0.5f), a));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdTriangle(x, y, 0.02f, 0.42f, 0.72f, 0.42f, 0.37f, -0.22f, 0.08f), a, b));
                s.glass(GlassIconEngine.GlassLayer.milky(
                    (x, y) -> GlassIconEngine.sdTriangle(x, y, -0.68f, 0.50f, 0.28f, 0.50f, -0.20f, -0.34f, 0.09f)));
                break;

            case "calendar":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0f, -0.28f, 0.50f, 0.28f, 0.11f), a, b));
                s.glass(GlassIconEngine.GlassLayer.milky(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0f, 0.12f, 0.52f, 0.46f, 0.12f)));
                s.accent(GlassIconEngine.BackLayer.soft(
                    (x, y) -> Math.min(
                        GlassIconEngine.sdCapsule(x, y, -0.24f, -0.64f, -0.24f, -0.42f, 0.055f),
                        GlassIconEngine.sdCapsule(x, y,  0.24f, -0.64f,  0.24f, -0.42f, 0.055f)),
                    0xCDD3DF, 0x8F98A9, 0.06f, 0.96f, 0.05f));
                break;

            case "bubbles_left":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdSpeechBubble(x, y, 0.20f + dx, -0.08f + dy, 0.39f * sc, 0.33f * sc, 0.20f, true), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdSpeechBubble(x, y, -0.14f, 0.08f, 0.44f * sc, 0.37f * sc, 0.24f, false), milkTint, 0.72f, 1.02f));
                break;

            case "bubbles_right":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdSpeechBubble(x, y, -0.20f + dx, -0.08f + dy, 0.39f * sc, 0.33f * sc, 0.20f, false), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdSpeechBubble(x, y, 0.14f, 0.08f, 0.44f * sc, 0.37f * sc, 0.24f, true), milkTint, 0.72f, 1.02f));
                break;

            case "envelope":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.06f + dx, -0.10f + dy, 0.50f * sc, 0.36f * sc, 0.10f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.04f, 0.14f, 0.54f * sc, 0.36f * sc, 0.10f), milkTint, 0.72f, 1.02f));
                break;

            case "envelope_letter":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, 0.0f + dx, -0.18f + dy, 0.38f, 0.36f, 0.09f, tilt * 0.6f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.0f, 0.18f, 0.54f, 0.34f, 0.11f), milkTint, 0.72f, 1.04f));
                break;

            case "pin_base":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> {
                        float t = GlassIconEngine.smin(
                            GlassIconEngine.sdTriangle(x, y, -0.58f, 0.56f, 0.58f, 0.56f, 0.0f, -0.18f, 0.09f),
                            GlassIconEngine.sdRoundBox(x, y, 0f, 0.42f, 0.42f, 0.18f, 0.09f), 0.08f);
                        return GlassIconEngine.smax(t, -(y - 0.12f), 0.06f);
                    }, a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdMapPin(x, y, 0f, -0.06f, 0.36f), milkTint, 0.73f, 1.02f));
                break;

            case "cloud_sun":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.24f + dx, -0.20f + dy, 0.30f), a, b));
                s.glass(GlassIconEngine.GlassLayer.milky(
                    (x, y) -> GlassIconEngine.sdCloud(x, y, -0.08f, 0.12f, 1.05f)));
                break;

            case "cloud_front":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCloud(x, y, 0.14f + dx, -0.10f + dy, 0.90f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCloud(x, y, -0.08f, 0.14f, 1.02f), milkTint, 0.73f, 1.00f));
                break;

            case "dual_person":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdPerson(x, y, 0.22f + dx, -0.04f + dy, 1.06f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdPerson(x, y, -0.16f, 0.10f, 1.12f), milkTint, 0.73f, 1.0f));
                break;

            case "camera":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.22f + dx, -0.08f + dy, 0.36f, 0.34f, 0.11f, -14f + tilt * 0.4f), a, b));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.14f, -0.34f, 0.17f, 0.10f, 0.06f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.04f, 0.10f, 0.50f, 0.39f, 0.14f), milkTint, 0.70f, 1.04f));
                s.accent(GlassIconEngine.BackLayer.soft(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.36f, -0.13f, 0.045f), 0xFFFFFF, mixHex(a, 0xFFFFFF, 0.65f), 0.04f, 0.95f, 0.12f));
                break;

            case "gallery_alt":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.16f, -0.10f, 0.44f, 0.38f, 0.13f, -12f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.08f, 0.10f, 0.48f, 0.40f, 0.14f), milkTint, 0.70f, 1.04f));
                break;

            case "video_cam":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdTriangle(x, y, 0.24f, 0.02f, 0.66f, -0.28f, 0.66f, 0.32f, 0.075f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.14f, 0.02f, 0.48f, 0.36f, 0.14f), milkTint, 0.70f, 1.06f));
                break;

            case "wallet":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, 0.0f + dx, -0.22f + dy, 0.42f, 0.28f, 0.09f, -11f + tilt * 0.4f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.02f, 0.10f, 0.52f, 0.39f, 0.13f), milkTint, 0.71f, 1.04f));
                s.accent(GlassIconEngine.BackLayer.soft(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.36f, 0.10f, 0.072f), a, b, 0.06f, 0.94f, 0.22f));
                break;

            case "piggy_coin":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.02f, -0.36f, 0.20f), a, b));
                s.back(GlassIconEngine.BackLayer.soft(
                    (x, y) -> Math.min(
                        GlassIconEngine.sdCircle(x, y, -0.14f, 0.12f, 0.14f),
                        GlassIconEngine.sdCircle(x, y,  0.22f, 0.12f, 0.14f)), a, b, 0.10f, 0.92f, 0.28f));
                s.glass(GlassIconEngine.GlassLayer.milky(
                    (x, y) -> {
                        float body = GlassIconEngine.sdEllipseApprox(x, y, 0.02f, 0.08f, 0.49f, 0.37f);
                        float snout = GlassIconEngine.sdRoundBox(x, y, -0.46f, 0.10f, 0.12f, 0.10f, 0.06f);
                        float ear = GlassIconEngine.sdTriangle(x, y, -0.26f, -0.20f, -0.04f, -0.24f, -0.24f, -0.42f, 0.05f);
                        float l1 = GlassIconEngine.sdRoundBox(x, y, -0.22f, 0.40f, 0.09f, 0.14f, 0.05f);
                        float l2 = GlassIconEngine.sdRoundBox(x, y,  0.24f, 0.40f, 0.09f, 0.14f, 0.05f);
                        return GlassIconEngine.smin(GlassIconEngine.smin(body, snout, 0.05f),
                            GlassIconEngine.smin(ear, Math.min(l1, l2), 0.05f), 0.04f);
                    }));
                s.accent(GlassIconEngine.BackLayer.soft(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.26f, -0.02f, 0.040f), 0xFFFFFF, 0xFFF3D1, 0.04f, 0.95f, 0.08f));
                break;

            case "disc_stack":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.15f + dx, -0.08f + dy, 0.44f * sc), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.13f, 0.08f, 0.44f * sc), milkTint, 0.70f, 1.06f));
                break;

            case "orb_overlap":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.18f + dx, -0.12f + dy, 0.41f * sc), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.12f, 0.10f, 0.46f * sc), milkTint, 0.71f, 1.05f));
                break;

            case "orb_pair":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.24f + dx, 0.04f + dy, 0.34f * sc), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.16f, -0.02f, 0.44f * sc), milkTint, 0.71f, 1.04f));
                break;

            case "orb_diag":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.18f + dx, 0.16f + dy, 0.39f * sc), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.12f, -0.10f, 0.45f * sc), milkTint, 0.71f, 1.06f));
                break;

            case "orb_ring":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRing(x, y, 0.08f + dx, -0.08f + dy, 0.36f, 0.16f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.06f, 0.06f, 0.45f * sc), milkTint, 0.71f, 1.05f));
                break;

            case "dual_gear":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdGear(x, y, -0.22f + dx, -0.18f + dy, 0.36f, 8, 0.12f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdGear(x, y, 0.12f, 0.14f, 0.43f, 8, 0.15f), milkTint, 0.72f, 1.04f));
                break;

            case "double_doc":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.14f + dx, -0.10f + dy, 0.36f, 0.46f, 0.09f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.10f, 0.08f, 0.40f, 0.49f, 0.10f), milkTint, 0.72f, 1.02f));
                break;

            case "bookmark":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.16f + dx, -0.12f + dy, 0.34f, 0.40f, 0.11f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdBookmark(x, y, -0.12f, 0.08f, 0.38f, 0.48f, 0.11f), milkTint, 0.70f, 1.06f));
                break;

            case "badge_ribbon":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdBookmark(x, y, 0.0f, 0.24f, 0.28f, 0.40f, 0.09f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.0f, -0.12f, 0.46f), milkTint, 0.72f, 1.05f));
                break;

            case "shield":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdShield(x, y, 0.14f + dx, -0.06f + dy, 0.33f, 0.49f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdShield(x, y, -0.07f, 0.06f, 0.36f, 0.54f), milkTint, 0.72f, 1.04f));
                break;

            case "lock_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdArc(x, y, 0.0f, -0.12f, 0.27f, 0.095f, -180f, 0f), a, b));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.18f + dx, 0.02f + dy, 0.32f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.04f, 0.18f, 0.44f, 0.34f, 0.14f), milkTint, 0.72f, 1.04f));
                break;

            case "dual_heart":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdHeart(x, y, 0.22f + dx, 0.08f + dy, 0.44f, 18f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdHeart(x, y, -0.12f, -0.02f, 0.62f, -10f), milkTint, 0.70f, 1.06f));
                break;

            case "shopping_bag":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.20f + dx, -0.06f + dy, 0.27f, 0.34f, 0.10f), a, b));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdArc(x, y, 0.08f, -0.26f, 0.19f, 0.052f, -180f, 0f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.08f, 0.14f, 0.41f, 0.37f, 0.14f), milkTint, 0.71f, 1.04f));
                break;

            case "controller":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.12f + dx, -0.14f + dy, 0.40f, 0.30f, 0.18f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> {
                        float bar = GlassIconEngine.sdRoundBox(x, y, 0.04f, 0.08f, 0.48f, 0.28f, 0.22f);
                        float g1 = GlassIconEngine.sdCircle(x, y, -0.26f, 0.26f, 0.20f);
                        float g2 = GlassIconEngine.sdCircle(x, y,  0.34f, 0.26f, 0.20f);
                        return GlassIconEngine.smin(bar, Math.min(g1, g2), 0.10f);
                    }, milkTint, 0.70f, 1.05f));
                break;

            case "play_card":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.16f + dx, -0.10f + dy, 0.42f, 0.34f, 0.13f, -12f + tilt * 0.4f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.08f, 0.10f, 0.48f, 0.36f, 0.14f), milkTint, 0.71f, 1.04f));
                break;

            case "card_soft":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.16f + dx, -0.10f + dy, 0.40f, 0.40f, 0.15f, -14f + tilt * 0.5f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.10f, 0.10f, 0.43f, 0.43f, 0.17f), milkTint, 0.71f, 1.04f));
                break;

            case "card_tilt":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, 0.14f + dx, -0.10f + dy, 0.39f, 0.42f, 0.15f, 14f + tilt * 0.4f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.08f, 0.10f, 0.43f, 0.44f, 0.16f, -4f), milkTint, 0.71f, 1.04f));
                break;

            case "diamond_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdPolygon(x, y, 0.14f + dx, -0.12f + dy, 0.42f, 4, 0f, 0.10f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdPolygon(x, y, -0.08f, 0.08f, 0.48f, 4, 0f, 0.12f), milkTint, 0.71f, 1.05f));
                break;

            case "hex_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdPolygon(x, y, 0.16f + dx, -0.10f + dy, 0.40f, 6, 30f, 0.09f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdPolygon(x, y, -0.08f, 0.08f, 0.46f, 6, 30f, 0.11f), milkTint, 0.71f, 1.05f));
                break;

            case "pill_pair":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.16f + dx, -0.14f + dy, 0.40f, 0.24f, 0.22f, -20f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, 0.08f, 0.10f, 0.45f, 0.28f, 0.26f, -12f), milkTint, 0.72f, 1.04f));
                break;

            case "pill_vertical":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.16f + dx, -0.08f + dy, 0.26f, 0.42f, 0.24f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.10f, 0.08f, 0.30f, 0.46f, 0.28f), milkTint, 0.72f, 1.04f));
                break;

            case "home_card":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.26f + dx, -0.22f + dy, 0.28f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> {
                        float roof = GlassIconEngine.sdTriangle(x, y, -0.52f, 0.06f, 0.40f, 0.06f, -0.06f, -0.42f, 0.09f);
                        float box = GlassIconEngine.sdRoundBox(x, y, -0.06f, 0.22f, 0.38f, 0.30f, 0.10f);
                        return GlassIconEngine.smin(roof, box, 0.06f);
                    }, milkTint, 0.72f, 1.04f));
                break;

            case "droplet_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdDroplet(x, y, 0.14f + dx, -0.08f + dy, 0.36f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdDroplet(x, y, -0.10f, 0.08f, 0.42f), milkTint, 0.71f, 1.05f));
                break;

            case "bell_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.0f, 0.42f, 0.17f), a, b));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.20f, -0.20f, 0.28f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> {
                        float dome = GlassIconEngine.sdRoundBox(x, y, -0.04f, -0.02f, 0.34f, 0.36f, 0.30f);
                        float brim = GlassIconEngine.sdCapsule(x, y, -0.46f, 0.24f, 0.38f, 0.24f, 0.11f);
                        return GlassIconEngine.smin(dome, brim, 0.08f);
                    }, milkTint, 0.72f, 1.04f));
                break;

            case "mic_stage":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.20f + dx, -0.14f + dy, 0.32f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.06f, 0.02f, 0.38f, 0.46f, 0.26f), milkTint, 0.72f, 1.04f));
                break;

            case "battery":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.56f, 0.02f, 0.10f, 0.20f, 0.06f), a, b));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.18f, -0.14f, 0.34f, 0.24f, 0.10f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.0f, 0.04f, 0.50f, 0.32f, 0.12f), milkTint, 0.72f, 1.04f));
                break;

            case "swap_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.16f, -0.18f, 0.36f, 0.28f, 0.18f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.10f, 0.12f, 0.44f, 0.34f, 0.22f), milkTint, 0.72f, 1.04f));
                break;

            case "palette_orb":
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.22f, -0.22f, 0.24f), a, b));
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, -0.24f, 0.18f, 0.26f), b, mixHex(b, 0x38BDF8, 0.5f)));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.0f, 0.02f, 0.46f), milkTint, 0.70f, 1.06f));
                break;

            default:
                s.back(GlassIconEngine.BackLayer.simple(
                    (x, y) -> GlassIconEngine.sdCircle(x, y, 0.16f, -0.12f, 0.40f), a, b));
                s.glass(GlassIconEngine.GlassLayer.tinted(
                    (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.06f, 0.10f, 0.46f, 0.38f, 0.18f), milkTint, 0.72f, 1.04f));
                break;
        }

        // Apply inner embossed glyph or crisp monogram overlay centered on front glass component
        float gx = glyphCenterX(e.archetype);
        float gy = glyphCenterY(e.archetype);
        applyGlyph(s, e.glyph, gx, gy, a, b);

        return s;
    }

    private static float glyphCenterX(String arch) {
        switch (arch) {
            case "bubbles_left": return -0.14f;
            case "bubbles_right": return 0.14f;
            case "envelope": return -0.04f;
            case "pin_base": return 0.0f;
            case "camera": return 0.04f;
            case "gallery_alt": return 0.08f;
            case "video_cam": return -0.14f;
            case "wallet": return -0.02f;
            case "disc_stack": return 0.13f;
            case "orb_overlap": return -0.12f;
            case "orb_pair": return -0.16f;
            case "orb_diag": return 0.12f;
            case "orb_ring": return -0.06f;
            case "double_doc": return -0.10f;
            case "bookmark": return -0.12f;
            case "shield": return -0.08f;
            case "lock_orb": return -0.04f;
            case "shopping_bag": return 0.08f;
            case "controller": return 0.04f;
            case "play_card": return 0.08f;
            case "card_soft": return 0.10f;
            case "card_tilt": return -0.08f;
            case "diamond_orb": return -0.08f;
            case "hex_orb": return -0.08f;
            case "pill_pair": return 0.08f;
            case "pill_vertical": return -0.10f;
            case "home_card": return -0.06f;
            case "droplet_orb": return -0.10f;
            case "bell_orb": return -0.04f;
            case "mic_stage": return -0.06f;
            case "swap_orb": return -0.10f;
            case "folder": return -0.06f;
            case "folder_alt": return 0.04f;
            case "cloud_front": return -0.08f;
            default: return 0.0f;
        }
    }

    private static float glyphCenterY(String arch) {
        switch (arch) {
            case "bubbles_left": case "bubbles_right": return 0.08f;
            case "envelope": case "folder": case "folder_alt": case "cloud_front": return 0.14f;
            case "envelope_letter": case "lock_orb": return 0.18f;
            case "pin_base": return -0.14f;
            case "camera": case "gallery_alt": case "wallet": case "orb_overlap":
            case "play_card": case "card_soft": case "card_tilt": case "pill_pair": return 0.10f;
            case "badge_ribbon": return -0.12f;
            case "shopping_bag": return 0.14f;
            case "controller": return 0.09f;
            case "disc_stack": case "double_doc": case "bookmark": case "shield":
            case "diamond_orb": case "hex_orb": case "pill_vertical": case "droplet_orb": return 0.08f;
            case "orb_diag": return -0.10f;
            case "orb_ring": return 0.06f;
            case "home_card": return 0.22f;
            case "swap_orb": return 0.12f;
            default: return 0.0f;
        }
    }

    private static void applyGlyph(GlassIconEngine.IconSpec s, String g, float cx, float cy, int colorA, int colorB) {
        if (g == null || g.isEmpty() || g.equals("none") || g.equals("shield_none")) return;
        if (g.equals("cal_sat2")) {
            s.text(IconGlyphs.textGlyph("Sat", 0.50f, 0.48f, 0.095f, 0xD84C5266));
            s.text(IconGlyphs.textGlyph("2",   0.50f, 0.65f, 0.24f,  0xE8363B4D));
            return;
        }
        if (g.equals("cal_31")) {
            s.text(IconGlyphs.textGlyph("MON", 0.50f, 0.48f, 0.085f, 0xD84C5266));
            s.text(IconGlyphs.textGlyph("31",  0.50f, 0.65f, 0.22f,  0xE8363B4D));
            return;
        }
        if (g.startsWith("txt:")) {
            String txt = g.substring(4);
            float xf = (cx + 1f) * 0.5f;
            float yf = (cy + 1f) * 0.5f + 0.005f;
            float sz = txt.length() == 1 ? 0.23f : 0.18f;
            int fg = mixHex(colorA, 0xFFFFFF, 0.90f) | 0xF5000000;
            // Subtle crisp white-luminous monogram with soft backing shadow
            s.text(IconGlyphs.shadowTextGlyph(txt, xf, yf, sz, 0xF6FFFFFF));
            return;
        }

        GlassIconEngine.SDF sdf = null;
        switch (g) {
            case "dots": sdf = IconGlyphs.threeDots(); break;
            case "lines": sdf = IconGlyphs.docLines(4); break;
            case "plus": sdf = IconGlyphs.plus(); break;
            case "minus": sdf = IconGlyphs.minus(); break;
            case "cross": sdf = IconGlyphs.cross(); break;
            case "check": sdf = IconGlyphs.check(); break;
            case "double_check": sdf = IconGlyphs.doubleCheck(); break;
            case "play": sdf = IconGlyphs.play(); break;
            case "pause": sdf = IconGlyphs.pause(); break;
            case "fast_fwd": sdf = IconGlyphs.fastForward(); break;
            case "note": sdf = IconGlyphs.musicNote(); break;
            case "beamed": sdf = IconGlyphs.beamedNotes(); break;
            case "plane_paper": case "paper_plane": sdf = IconGlyphs.paperPlane(); break;
            case "phone": sdf = IconGlyphs.phoneHandset(); break;
            case "mail_v": sdf = IconGlyphs.mailV(); break;
            case "lens": sdf = IconGlyphs.cameraLens(); break;
            case "lens_dot": sdf = IconGlyphs.lensDot(); break;
            case "aperture": sdf = IconGlyphs.aperture(); break;
            case "star": sdf = IconGlyphs.star(); break;
            case "sparkle": sdf = IconGlyphs.sparkle(); break;
            case "sparkle_pair": sdf = IconGlyphs.sparklePair(); break;
            case "heart": sdf = IconGlyphs.heart(); break;
            case "bolt": sdf = IconGlyphs.bolt(); break;
            case "wifi": sdf = IconGlyphs.wifi(); break;
            case "waves": sdf = IconGlyphs.soundWaves(); break;
            case "spotify": sdf = IconGlyphs.spotifyWaves(); break;
            case "bluetooth": sdf = IconGlyphs.bluetooth(); break;
            case "clock": sdf = IconGlyphs.clockHands(-110f, -30f); break;
            case "sliders": sdf = IconGlyphs.sliders(); break;
            case "bars": sdf = IconGlyphs.bars(); break;
            case "trend": sdf = IconGlyphs.trendUp(); break;
            case "download": sdf = IconGlyphs.downloadArrow(); break;
            case "upload": sdf = IconGlyphs.uploadArrow(); break;
            case "swap": sdf = IconGlyphs.swapArrows(); break;
            case "keyhole": sdf = IconGlyphs.keyhole(); break;
            case "eye": sdf = IconGlyphs.eye(); break;
            case "grid": sdf = IconGlyphs.gridDots(); break;
            case "code": sdf = IconGlyphs.codeBrackets(); break;
            case "terminal": sdf = IconGlyphs.terminalPrompt(); break;
            case "git": sdf = IconGlyphs.gitBranch(); break;
            case "magnifier": sdf = IconGlyphs.magnifier(); break;
            case "globe": sdf = IconGlyphs.globeGrid(); break;
            case "compass": sdf = IconGlyphs.compassNeedle(); break;
            case "mic": sdf = IconGlyphs.micCapsule(); break;
            case "dpad": sdf = IconGlyphs.dpad(); break;
            case "buttons": case "gamepad": sdf = IconGlyphs.gameButtons(); break;
            case "bag_handle": sdf = (x, y) -> GlassIconEngine.sdArc(x, y, 0f, -0.10f, 0.14f, 0.028f, 22f, 158f); break;
            case "cart": sdf = IconGlyphs.cart(); break;
            case "tag": sdf = IconGlyphs.tagPercent(); break;
            case "crown": sdf = IconGlyphs.crown(); break;
            case "calc": sdf = IconGlyphs.calcGrid(); break;
            case "battery": sdf = IconGlyphs.batteryBar(); break;
            case "qr": sdf = IconGlyphs.qrCorner(); break;
            case "fingerprint": sdf = IconGlyphs.fingerArc(); break;
            case "sun": sdf = IconGlyphs.sunGlyph(); break;
            case "plane": sdf = IconGlyphs.planeGlyph(); break;
            case "pin_dot": sdf = IconGlyphs.pinDot(); break;
            case "link": sdf = IconGlyphs.linkChain(); break;
            case "infinity": sdf = IconGlyphs.infinity(); break;
            case "home": sdf = IconGlyphs.homeRoof(); break;
            case "bell": sdf = IconGlyphs.bell(); break;
            case "leaf": sdf = IconGlyphs.leaf(); break;
            case "speaker": sdf = IconGlyphs.speaker(); break;
            case "wallet_line": sdf = IconGlyphs.walletCardLine(); break;
            case "pie": sdf = IconGlyphs.pieSlice(); break;
            case "checklist": sdf = IconGlyphs.checklist(); break;
            case "layers": sdf = IconGlyphs.layers(); break;
            case "ring_dot": sdf = IconGlyphs.ringDot(); break;
            case "hash": sdf = IconGlyphs.hash(); break;
            case "diamond": sdf = IconGlyphs.diamond(); break;
            case "train": sdf = IconGlyphs.trainFront(); break;
            case "film": sdf = IconGlyphs.filmStrip(); break;
            case "chip": sdf = IconGlyphs.gridDots(); break;
            default:
                throw new IllegalArgumentException("Unmapped glyph: " + g);
        }
        final GlassIconEngine.SDF shifted = IconGlyphs.shift(sdf, cx, cy);
        s.glyph(GlassIconEngine.GlyphLayer.white(shifted));
    }

    // ==================== APP LAUNCHER ICONS ====================

    private static void generateAppLauncherIcons(File resDir) throws Exception {
        GlassIconEngine.IconSpec fgSpec = new GlassIconEngine.IconSpec()
            .seed(777)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdCircle(x, y, 0.16f, -0.14f, 0.34f), 0x7C4DFF, 0x38BDF8))
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdCircle(x, y, -0.18f, 0.14f, 0.28f), 0xFF6BA6, 0xA855F7))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.02f, 0.02f, 0.36f, 0.36f, 0.16f)))
            .glyph(GlassIconEngine.GlyphLayer.white(IconGlyphs.shift(IconGlyphs.sparklePair(), -0.02f, 0.02f)));

        BufferedImage fg = GlassIconEngine.render(fgSpec, 432);
        File fgOut = new File(resDir, "drawable-nodpi/ic_launcher_foreground.png");
        GlassIconEngine.savePng(fg, fgOut);

        // Render full legacy icons across mipmap densities
        int[][] densities = {{48, 0}, {72, 1}, {96, 2}, {144, 3}, {192, 4}};
        String[] folders = {"mipmap-mdpi", "mipmap-hdpi", "mipmap-xhdpi", "mipmap-xxhdpi", "mipmap-xxxhdpi"};
        for (int[] d : densities) {
            int sz = d[0];
            File dir = new File(resDir, folders[d[1]]);
            dir.mkdirs();
            BufferedImage leg = new BufferedImage(sz, sz, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = leg.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.setPaint(new GradientPaint(0, 0, new Color(0xF0EEFF), sz, sz, new Color(0xE0F2FE)));
            g.fillRoundRect(0, 0, sz, sz, Math.round(sz * 0.26f), Math.round(sz * 0.26f));
            int pad = Math.round(sz * 0.04f);
            g.drawImage(fg, pad, pad, sz - pad * 2, sz - pad * 2, null);
            g.dispose();
            ImageIO.write(leg, "PNG", new File(dir, "ic_launcher.png"));

            BufferedImage rnd = new BufferedImage(sz, sz, BufferedImage.TYPE_INT_ARGB);
            Graphics2D gr = rnd.createGraphics();
            gr.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            gr.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            gr.setPaint(new GradientPaint(0, 0, new Color(0xF0EEFF), sz, sz, new Color(0xE0F2FE)));
            gr.fillOval(0, 0, sz, sz);
            gr.drawImage(fg, pad, pad, sz - pad * 2, sz - pad * 2, null);
            gr.dispose();
            ImageIO.write(rnd, "PNG", new File(dir, "ic_launcher_round.png"));
        }
    }

    // ==================== ANDROID ICON-PACK METADATA ====================

    private static void writeAppFilterXml(List<IconCatalog.Entry> entries, File out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        sb.append("<resources>\n");
        sb.append("    <scale factor=\"1.0\" />\n");
        Set<String> seen = new HashSet<>();
        for (IconCatalog.Entry e : entries) {
            for (String comp : e.components) {
                if (seen.add(comp)) {
                    sb.append("    <item component=\"ComponentInfo{")
                      .append(escXml(comp))
                      .append("}\" drawable=\"")
                      .append(e.drawable)
                      .append("\" />\n");
                }
            }
        }
        sb.append("</resources>\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeDrawableXml(List<IconCatalog.Entry> entries, File out) throws Exception {
        Map<String, List<IconCatalog.Entry>> byCat = new LinkedHashMap<>();
        for (IconCatalog.Entry e : entries) {
            byCat.computeIfAbsent(e.category, k -> new ArrayList<>()).add(e);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        sb.append("<resources>\n");
        sb.append("    <version>1</version>\n");
        for (Map.Entry<String, List<IconCatalog.Entry>> c : byCat.entrySet()) {
            sb.append("    <category title=\"").append(escXml(c.getKey())).append("\" />\n");
            for (IconCatalog.Entry e : c.getValue()) {
                sb.append("    <item drawable=\"").append(e.drawable).append("\" />\n");
            }
        }
        sb.append("</resources>\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeThemeResourcesXml(List<IconCatalog.Entry> entries, File out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        sb.append("<Theme version=\"1\">\n");
        sb.append("    <Label value=\"GlAsSiCoN\" />\n");
        sb.append("    <Wallpaper image=\"\" />\n");
        sb.append("    <LockScreenWallpaper image=\"\" />\n");
        sb.append("    <ThemePreview image=\"ic_launcher\" />\n");
        sb.append("    <ThemePreviewWork image=\"ic_launcher\" />\n");
        sb.append("    <ThemePreviewMenu image=\"ic_launcher\" />\n");
        sb.append("    <DockMenuAppIcon selector=\"drawer\" />\n");
        for (IconCatalog.Entry e : entries) {
            for (String comp : e.components) {
                sb.append("    <AppIcon name=\"").append(escXml(comp)).append("\" image=\"").append(e.drawable).append("\" />\n");
            }
        }
        sb.append("</Theme>\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeAppMapXml(List<IconCatalog.Entry> entries, File out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        sb.append("<appmap>\n");
        for (IconCatalog.Entry e : entries) {
            for (String comp : e.components) {
                String[] parts = comp.split("/", 2);
                if (parts.length == 2) {
                    sb.append("    <item class=\"").append(escXml(parts[1]))
                      .append("\" name=\"").append(e.drawable).append("\" />\n");
                }
            }
        }
        sb.append("</appmap>\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeThemeInfoXml(List<IconCatalog.Entry> entries, File out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        sb.append("<themeInfo>\n");
        sb.append("    <packageName>com.glassicon.pack</packageName>\n");
        sb.append("    <versionName>1.0.1</versionName>\n");
        sb.append("    <versionCode>2</versionCode>\n");
        sb.append("    <themeName>GlAsSiCoN</themeName>\n");
        sb.append("    <themePoint>Milky frosted 3D glass icons for Vivo OriginOS 7</themePoint>\n");
        sb.append("    <themeAuthor>GlAsSiCoN Studio</themeAuthor>\n");
        sb.append("    <themeType>icon</themeType>\n");
        sb.append("    <preview img1=\"ic_camera\" img2=\"ic_gallery\" img3=\"ic_music\" />\n");
        sb.append("    <iconCount>").append(entries.size()).append("</iconCount>\n");
        sb.append("</themeInfo>\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeIconPackValuesXml(List<IconCatalog.Entry> entries, File out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        sb.append("<resources xmlns:tools=\"http://schemas.android.com/tools\" tools:ignore=\"MissingTranslation\">\n");
        sb.append("    <string-array name=\"icon_pack\" translatable=\"false\">\n");
        for (IconCatalog.Entry e : entries) {
            sb.append("        <item>").append(e.drawable).append("</item>\n");
        }
        sb.append("    </string-array>\n\n");
        sb.append("    <string-array name=\"icon_filters\" translatable=\"false\">\n");
        Set<String> cats = new LinkedHashSet<>();
        for (IconCatalog.Entry e : entries) cats.add(e.category);
        for (String c : cats) {
            sb.append("        <item>").append(escXml(c)).append("</item>\n");
        }
        sb.append("    </string-array>\n");
        sb.append("</resources>\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeCatalogJson(List<IconCatalog.Entry> entries, File out) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"packName\": \"GlAsSiCoN\",\n");
        sb.append("  \"version\": \"1.0.0\",\n");
        sb.append("  \"targetDevice\": \"Vivo V70 Elite (V2548) • Android 17 • OriginOS 7\",\n");
        sb.append("  \"iconSizePx\": ").append(ICON_SIZE).append(",\n");
        sb.append("  \"count\": ").append(entries.size()).append(",\n");
        sb.append("  \"icons\": [\n");
        for (int i = 0; i < entries.size(); i++) {
            IconCatalog.Entry e = entries.get(i);
            sb.append("    {\n");
            sb.append("      \"drawable\": \"").append(escJson(e.drawable)).append("\",\n");
            sb.append("      \"label\": \"").append(escJson(e.label)).append("\",\n");
            sb.append("      \"category\": \"").append(escJson(e.category)).append("\",\n");
            sb.append("      \"keywords\": \"").append(escJson(e.keywords)).append("\",\n");
            sb.append("      \"accentHex\": \"").append(String.format("#%06X", e.colorA)).append("\",\n");
            sb.append("      \"secondaryHex\": \"").append(String.format("#%06X", e.colorB)).append("\",\n");
            sb.append("      \"components\": [");
            for (int j = 0; j < e.components.length; j++) {
                if (j > 0) sb.append(", ");
                sb.append("\"").append(escJson(e.components[j])).append("\"");
            }
            sb.append("]\n");
            sb.append("    }").append(i < entries.size() - 1 ? "," : "").append("\n");
        }
        sb.append("  ]\n}\n");
        Files.writeString(out.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeShowcase(Map<String, BufferedImage> cache, List<String> order, File out, boolean dark) throws Exception {
        int cols = 6, rows = 4, cell = 200, pad = 48;
        int w = cols * cell + pad * 2;
        int h = rows * cell + pad * 2 + 72;
        BufferedImage canvas = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = canvas.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g.setPaint(new GradientPaint(0, 0,
            new Color(dark ? 0x0E1016 : 0xF5F7FC),
            w, h,
            new Color(dark ? 0x161923 : 0xE9EEFA)));
        g.fillRect(0, 0, w, h);

        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        g.setColor(new Color(dark ? 0xEEF2FF : 0x262C40));
        g.drawString("GlAsSiCoN — 24 Icon Showcase (" + (dark ? "Dark" : "Light") + " Mode, 324 Total)", pad, 48);

        for (int i = 0; i < order.size(); i++) {
            String key = order.get(i);
            BufferedImage img = cache.get(key);
            if (img == null) continue;
            int col = i % cols, row = i / cols;
            int cx = pad + col * cell + cell / 2;
            int cy = 72 + pad + row * cell + cell / 2 - 12;
            int drawSz = 148;
            g.drawImage(img, cx - drawSz / 2, cy - drawSz / 2, drawSz, drawSz, null);
            String label = key.replace("ic_", "").replace("_", " ");
            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
            g.setColor(new Color(dark ? 0x9FAAC4 : 0x566078));
            int lw = g.getFontMetrics().stringWidth(label);
            g.drawString(label, cx - lw / 2, cy + drawSz / 2 + 20);
        }
        g.dispose();
        ImageIO.write(canvas, "PNG", out);
    }

    private static int mixHex(int c1, int c2, float t) {
        int r1 = (c1 >> 16) & 0xFF, g1 = (c1 >> 8) & 0xFF, b1 = c1 & 0xFF;
        int r2 = (c2 >> 16) & 0xFF, g2 = (c2 >> 8) & 0xFF, b2 = c2 & 0xFF;
        int r = Math.round(r1 + (r2 - r1) * t);
        int g = Math.round(g1 + (g2 - g1) * t);
        int b = Math.round(b1 + (b2 - b1) * t);
        return (r << 16) | (g << 8) | b;
    }

    private static String escXml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private static String escJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    private static String sha256(byte[] data) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] d = md.digest(data);
        StringBuilder sb = new StringBuilder(64);
        for (byte b : d) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}
