import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.imageio.ImageIO;

/**
 * Phase 1: Generate 12 reference-matching GlAsSiCoN sample icons +
 * Light / Dark / Ambient Gradient showcase sheets for visual verification.
 */
public final class SampleIcons12 {

    public static void main(String[] args) throws Exception {
        File outDir = new File(args.length > 0 ? args[0] : "samples");
        outDir.mkdirs();

        Map<String, GlassIconEngine.IconSpec> specs = buildSamples();
        Map<String, BufferedImage> rendered = new LinkedHashMap<>();

        long t0 = System.currentTimeMillis();
        for (Map.Entry<String, GlassIconEngine.IconSpec> e : specs.entrySet()) {
            BufferedImage img = GlassIconEngine.render(e.getValue(), 288);
            File f = new File(outDir, e.getKey() + ".png");
            GlassIconEngine.savePng(img, f);
            rendered.put(e.getKey(), img);
            System.out.println("Rendered " + f.getName() + " (" + (f.length() / 1024) + " KB)");
        }
        long dt = System.currentTimeMillis() - t0;
        System.out.println("Total 12 samples rendered in " + dt + " ms");

        writeSheet(rendered, new File(outDir, "sheet_light.png"), 0);
        writeSheet(rendered, new File(outDir, "sheet_dark.png"), 1);
        writeSheet(rendered, new File(outDir, "sheet_ambient.png"), 2);
        System.out.println("Saved comparison sheets.");
    }

    static Map<String, GlassIconEngine.IconSpec> buildSamples() {
        Map<String, GlassIconEngine.IconSpec> m = new LinkedHashMap<>();

        // 1. Files / Folder — sky-blue folder back + milky frosted front flap
        m.put("ic_files", new GlassIconEngine.IconSpec()
            .seed(101)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdFolderBack(x, y, 0.08f, -0.04f, 0.56f, 0.44f),
                0x29A3FF, 0x52C2FF))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.06f, 0.14f, 0.56f, 0.36f, 0.10f)))
        );

        // 2. Gallery / Photos — orange sun + orange mountain peak + milky frosted front mountain
        m.put("ic_gallery", new GlassIconEngine.IconSpec()
            .seed(102)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdCircle(x, y, -0.02f, -0.40f, 0.19f),
                0xFFB338, 0xFF7B24))
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdTriangle(x, y, 0.02f, 0.42f, 0.72f, 0.42f, 0.37f, -0.22f, 0.08f),
                0xFF9329, 0xFF6A1F))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdTriangle(x, y, -0.68f, 0.50f, 0.28f, 0.50f, -0.20f, -0.34f, 0.09f)))
        );

        // 3. Calendar — coral-red top header + milky frosted body + metallic/frost binder rings + "Sat 2"
        m.put("ic_calendar", new GlassIconEngine.IconSpec()
            .seed(103)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0f, -0.28f, 0.50f, 0.28f, 0.11f),
                0xFF5E52, 0xFF312E))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0f, 0.12f, 0.52f, 0.46f, 0.12f)))
            .accent(GlassIconEngine.BackLayer.soft(
                (x, y) -> Math.min(
                    GlassIconEngine.sdCapsule(x, y, -0.24f, -0.64f, -0.24f, -0.42f, 0.055f),
                    GlassIconEngine.sdCapsule(x, y,  0.24f, -0.64f,  0.24f, -0.42f, 0.055f)),
                0xC7CDD9, 0x8F98A9, 0.06f, 0.96f, 0.06f))
            .text((g, s) -> {
                GlassIconEngine.drawCenteredText(g, "Sat", s / 2, Math.round(s * 0.48f), s * 0.095f, 0xD84C5266, true);
                GlassIconEngine.drawCenteredText(g, "2",   s / 2, Math.round(s * 0.65f), s * 0.24f,  0xE8363B4D, true);
            })
        );

        // 4. Messages — magenta-purple bubble behind + milky frosted bubble in front + "..." dots
        m.put("ic_messages", new GlassIconEngine.IconSpec()
            .seed(104)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdSpeechBubble(x, y, 0.20f, -0.06f, 0.39f, 0.33f, 0.20f, true),
                0xC23BFF, 0x8B2BFF))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdSpeechBubble(x, y, -0.14f, 0.08f, 0.44f, 0.37f, 0.24f, false)))
            .glyph(GlassIconEngine.GlyphLayer.white((x, y) -> {
                float d1 = GlassIconEngine.sdCircle(x, y, -0.31f, 0.08f, 0.052f);
                float d2 = GlassIconEngine.sdCircle(x, y, -0.14f, 0.08f, 0.052f);
                float d3 = GlassIconEngine.sdCircle(x, y,  0.03f, 0.08f, 0.052f);
                return Math.min(d1, Math.min(d2, d3));
            }))
        );

        // 5. Mail — rose-magenta card peeking behind + milky frosted envelope front with crisp V-flap
        m.put("ic_mail", new GlassIconEngine.IconSpec()
            .seed(105)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.06f, -0.10f, 0.50f, 0.36f, 0.10f),
                0xEA46C8, 0x9F38F0))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.04f, 0.14f, 0.54f, 0.36f, 0.10f)))
            .glyph(GlassIconEngine.GlyphLayer.softWhite((x, y) -> {
                float l1 = GlassIconEngine.sdCapsule(x, y, -0.44f, -0.08f, -0.04f, 0.21f, 0.024f);
                float l2 = GlassIconEngine.sdCapsule(x, y,  0.36f, -0.08f, -0.04f, 0.21f, 0.024f);
                return Math.min(l1, l2);
            }, 0.90f))
        );

        // 6. Maps — vivid violet-magenta rounded trapezoid base + milky frosted 3D map pin
        m.put("ic_maps", new GlassIconEngine.IconSpec()
            .seed(106)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> {
                    float t = GlassIconEngine.smin(
                        GlassIconEngine.sdTriangle(x, y, -0.58f, 0.56f, 0.58f, 0.56f, 0.0f, -0.18f, 0.09f),
                        GlassIconEngine.sdRoundBox(x, y, 0f, 0.42f, 0.42f, 0.18f, 0.09f),
                        0.08f);
                    // Flat top clip for crisp trapezoid silhouette
                    return GlassIconEngine.smax(t, -(y - 0.12f), 0.06f);
                },
                0xE03BE0, 0x8C3DFF))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdMapPin(x, y, 0f, -0.06f, 0.36f)))
            .glyph(GlassIconEngine.GlyphLayer.softWhite(
                (x, y) -> GlassIconEngine.sdCircle(x, y, 0f, -0.14f, 0.14f), 0.85f))
        );

        // 7. Weather — golden amber sun peeking behind puffy milky frosted cloud
        m.put("ic_weather", new GlassIconEngine.IconSpec()
            .seed(107)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdCircle(x, y, 0.24f, -0.20f, 0.30f),
                0xFFD43B, 0xFF961A))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdCloud(x, y, -0.08f, 0.12f, 1.05f)))
        );

        // 8. Contacts — sky-blue person behind + milky frosted person in front
        m.put("ic_contacts", new GlassIconEngine.IconSpec()
            .seed(108)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdPerson(x, y, 0.22f, -0.04f, 1.08f),
                0x2CA3FF, 0x4E7BFF))
            .glass(GlassIconEngine.GlassLayer.milky(
                (x, y) -> GlassIconEngine.sdPerson(x, y, -0.16f, 0.10f, 1.12f)))
        );

        // 9. Camera — coral-peach angled back plate + milky frosted camera body + glowing shutter lens ring
        m.put("ic_camera", new GlassIconEngine.IconSpec()
            .seed(109)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, -0.22f, -0.08f, 0.36f, 0.34f, 0.11f, -14f),
                0xFF8B84, 0xFF566E))
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.14f, -0.34f, 0.17f, 0.10f, 0.06f),
                0xFF9A8B, 0xFF626F))
            .glass(GlassIconEngine.GlassLayer.tinted(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, 0.04f, 0.10f, 0.50f, 0.39f, 0.14f),
                0xFFE4E6, 0.68f, 1.05f))
            .glyph(GlassIconEngine.GlyphLayer.white((x, y) ->
                GlassIconEngine.sdRing(x, y, 0.04f, 0.11f, 0.17f, 0.048f)))
            .accent(GlassIconEngine.BackLayer.soft(
                (x, y) -> GlassIconEngine.sdCircle(x, y, 0.36f, -0.13f, 0.045f),
                0xFFFFFF, 0xFFE6EA, 0.04f, 0.95f, 0.12f))
        );

        // 10. Wallet — azure blue card peeking above + milky frosted ice-blue wallet body + clasp
        m.put("ic_wallet", new GlassIconEngine.IconSpec()
            .seed(110)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdRotRoundBox(x, y, 0.0f, -0.22f, 0.42f, 0.28f, 0.09f, -11f),
                0x2B95FF, 0x1CC6FF))
            .glass(GlassIconEngine.GlassLayer.tinted(
                (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.02f, 0.10f, 0.52f, 0.39f, 0.13f),
                0xCFE8FF, 0.70f, 1.05f))
            .glyph(GlassIconEngine.GlyphLayer.white((x, y) ->
                GlassIconEngine.sdRoundBox(x, y, -0.22f, 0.30f, 0.16f, 0.030f, 0.015f)))
            .accent(GlassIconEngine.BackLayer.soft(
                (x, y) -> GlassIconEngine.sdCircle(x, y, 0.36f, 0.10f, 0.075f),
                0x74C8FF, 0x4A98FF, 0.06f, 0.96f, 0.25f))
        );

        // 11. Music — violet-orchid disc behind + milky frosted note disc in front + glossy music note
        m.put("ic_music", new GlassIconEngine.IconSpec()
            .seed(111)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdCircle(x, y, -0.14f, -0.08f, 0.44f),
                0x9A5CFF, 0xE04BFF))
            .glass(GlassIconEngine.GlassLayer.tinted(
                (x, y) -> GlassIconEngine.sdCircle(x, y, 0.14f, 0.08f, 0.44f),
                0xEBD9FF, 0.70f, 1.08f))
            .glyph(GlassIconEngine.GlyphLayer.white((x, y) -> {
                float stem = GlassIconEngine.sdCapsule(x, y, 0.18f, -0.14f, 0.18f, 0.20f, 0.036f);
                float head = GlassIconEngine.sdEllipseApprox(x, y, 0.10f, 0.22f, 0.105f, 0.078f);
                float flag = GlassIconEngine.sdCapsule(x, y, 0.18f, -0.14f, 0.32f, -0.06f, 0.036f);
                return GlassIconEngine.smin(Math.min(stem, flag), head, 0.03f);
            }))
        );

        // 12. Settings — warm amber back gear + milky frosted peach-white front gear
        m.put("ic_settings", new GlassIconEngine.IconSpec()
            .seed(112)
            .back(GlassIconEngine.BackLayer.simple(
                (x, y) -> GlassIconEngine.sdGear(x, y, -0.22f, -0.18f, 0.36f, 8, 0.12f),
                0xFFB347, 0xFF6B35))
            .glass(GlassIconEngine.GlassLayer.tinted(
                (x, y) -> GlassIconEngine.sdGear(x, y, 0.12f, 0.14f, 0.43f, 8, 0.15f),
                0xFFE8D1, 0.72f, 1.04f))
        );

        return m;
    }

    private static void writeSheet(Map<String, BufferedImage> icons, File out, int mode) throws Exception {
        int cols = 4, rows = 3;
        int cell = 280;
        int pad = 60;
        int w = cols * cell + pad * 2;
        int h = rows * cell + pad * 2 + 80;
        BufferedImage canvas = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = canvas.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (mode == 0) {
            // Light milky studio backdrop
            g.setPaint(new GradientPaint(0, 0, new Color(0xF5F7FC), w, h, new Color(0xE8ECF6)));
            g.fillRect(0, 0, w, h);
        } else if (mode == 1) {
            // Deep obsidian dark backdrop
            g.setPaint(new GradientPaint(0, 0, new Color(0x101218), w, h, new Color(0x0A0B0F)));
            g.fillRect(0, 0, w, h);
        } else {
            // Soft ambient pastel aurora gradient backdrop
            g.setPaint(new GradientPaint(0, 0, new Color(0xEDE6FF), w, h, new Color(0xDCEFFF)));
            g.fillRect(0, 0, w, h);
            g.setPaint(new RadialGradientPaint(
                new Point2D.Float(w * 0.2f, h * 0.25f), w * 0.45f,
                new float[]{0f, 1f}, new Color[]{new Color(0x88FFD0E4, true), new Color(0x00FFD0E4, true)}));
            g.fillRect(0, 0, w, h);
            g.setPaint(new RadialGradientPaint(
                new Point2D.Float(w * 0.8f, h * 0.72f), w * 0.50f,
                new float[]{0f, 1f}, new Color[]{new Color(0x88B8E6FF, true), new Color(0x00B8E6FF, true)}));
            g.fillRect(0, 0, w, h);
        }

        String title = mode == 0 ? "GlAsSiCoN — 12 Samples (Light Mode)"
            : mode == 1 ? "GlAsSiCoN — 12 Samples (Dark Mode)"
            : "GlAsSiCoN — 12 Samples (Ambient Gradient Mode)";
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        g.setColor(mode == 1 ? new Color(0xE8ECF5) : new Color(0x2B3145));
        g.drawString(title, pad, 56);

        int idx = 0;
        for (Map.Entry<String, BufferedImage> e : icons.entrySet()) {
            int col = idx % cols;
            int row = idx / cols;
            int cx = pad + col * cell + cell / 2;
            int cy = 80 + pad + row * cell + cell / 2 - 14;
            int iconDraw = 212;
            g.drawImage(e.getValue(), cx - iconDraw / 2, cy - iconDraw / 2, iconDraw, iconDraw, null);
            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
            g.setColor(mode == 1 ? new Color(0xAAB4CA) : new Color(0x5B637A));
            String label = e.getKey().replace("ic_", "");
            int lw = g.getFontMetrics().stringWidth(label);
            g.drawString(label, cx - lw / 2, cy + iconDraw / 2 + 28);
            idx++;
        }
        g.dispose();
        ImageIO.write(canvas, "PNG", out);
    }
}
