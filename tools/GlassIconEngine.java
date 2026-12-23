import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * GlAsSiCoN 2.5D PBR Frosted-Glass SDF Icon Engine.
 *
 * Pure Java 17 optical renderer producing free-form organic overlapping
 * frosted-glass 3D icons matching the GlAsSiCoN visual language:
 *  - Soft inflated 3D pillow geometry via analytical Signed Distance Fields (SDF)
 *  - Translucent colored back component(s) with studio lighting & soft halo
 *  - Real multi-pass Gaussian frosted diffusion + normal-driven refraction
 *  - Milky translucent frosted front glass with Fresnel rim & etched micro-grain
 *  - Crisp embossed/frosted inner micro-glyphs
 *  - True alpha transparency (no square/circle container tiles)
 */
public final class GlassIconEngine {

    public static final int DEFAULT_SIZE = 512;

    /** Smooth color representation in linear-friendly RGB floats [0..1]. */
    public static final class RGB {
        public final float r, g, b;
        public RGB(float r, float g, float b) {
            this.r = r; this.g = g; this.b = b;
        }
        public static RGB hex(int hex) {
            return new RGB(
                ((hex >> 16) & 0xFF) / 255f,
                ((hex >> 8) & 0xFF) / 255f,
                (hex & 0xFF) / 255f
            );
        }
        public static RGB lerp(RGB a, RGB b, float t) {
            t = clamp01(t);
            return new RGB(
                a.r + (b.r - a.r) * t,
                a.g + (b.g - a.g) * t,
                a.b + (b.b - a.b) * t
            );
        }
        public RGB mix(RGB o, float t) { return lerp(this, o, t); }
        public RGB mul(float k) { return new RGB(clamp01(r * k), clamp01(g * k), clamp01(b * k)); }
    }

    @FunctionalInterface
    public interface SDF {
        float eval(float x, float y);
    }

    /** A colored layer rendered with 3D pillow shading and optional gradient. */
    public static final class BackLayer {
        public final SDF sdf;
        public final RGB colorA;
        public final RGB colorB;
        public final float gradAngleDeg;
        public final float inflateR;
        public final float alpha;
        public final float glowStrength;
        public final boolean glossy;
        public final float sheen;

        public BackLayer(SDF sdf, RGB colorA, RGB colorB, float gradAngleDeg,
                         float inflateR, float alpha, float glowStrength, float sheen) {
            this.sdf = sdf;
            this.colorA = colorA;
            this.colorB = colorB;
            this.gradAngleDeg = gradAngleDeg;
            this.inflateR = inflateR;
            this.alpha = alpha;
            this.glowStrength = glowStrength;
            this.glossy = true;
            this.sheen = sheen;
        }
        public static BackLayer simple(SDF sdf, int hexA, int hexB) {
            return new BackLayer(sdf, RGB.hex(hexA), RGB.hex(hexB), 135f, 0.18f, 0.96f, 0.17f, 0.28f);
        }
        public static BackLayer soft(SDF sdf, int hexA, int hexB, float inflate, float alpha, float glow) {
            return new BackLayer(sdf, RGB.hex(hexA), RGB.hex(hexB), 130f, inflate, alpha, glow, 0.30f);
        }
    }

    /** A milky translucent frosted-glass layer that refracts & blurs layers beneath it. */
    public static final class GlassLayer {
        public final SDF sdf;
        public final RGB tint;          // Subtle milky tint (mostly soft white-ice or pastel milk)
        public final float milkAlpha;   // Base milkiness [0.42..0.82]
        public final float frostAmount; // How strongly blurred back color bleeds through [0.55..1.15]
        public final float inflateR;    // 3D pillow inflation radius
        public final float rimStrength; // Crisp Fresnel edge highlight strength
        public final float refraction;  // Normal displacement amount
        public final float sheen;       // Broad studio softbox sheen

        public GlassLayer(SDF sdf, RGB tint, float milkAlpha, float frostAmount,
                          float inflateR, float rimStrength, float refraction, float sheen) {
            this.sdf = sdf;
            this.tint = tint;
            this.milkAlpha = milkAlpha;
            this.frostAmount = frostAmount;
            this.inflateR = inflateR;
            this.rimStrength = rimStrength;
            this.refraction = refraction;
            this.sheen = sheen;
        }
        public static GlassLayer milky(SDF sdf) {
            return new GlassLayer(sdf, new RGB(0.95f, 0.965f, 0.995f), 0.72f, 0.98f, 0.16f, 0.88f, 0.036f, 0.42f);
        }
        public static GlassLayer tinted(SDF sdf, int tintHex, float milkAlpha, float frost) {
            RGB t = RGB.hex(tintHex).mix(new RGB(0.96f, 0.975f, 1.0f), 0.58f);
            return new GlassLayer(sdf, t, milkAlpha, frost, 0.15f, 0.86f, 0.034f, 0.40f);
        }
        public static GlassLayer clearish(SDF sdf, int tintHex) {
            RGB t = RGB.hex(tintHex).mix(new RGB(0.97f, 0.98f, 1.0f), 0.42f);
            return new GlassLayer(sdf, t, 0.58f, 1.08f, 0.15f, 0.92f, 0.042f, 0.46f);
        }
    }

    /** Crisp embossed inner glyph layer rendered cleanly over glass. */
    public static final class GlyphLayer {
        public final SDF sdf;
        public final RGB color;
        public final float alpha;
        public final boolean embossed;
        public final float shadowAlpha;

        public GlyphLayer(SDF sdf, RGB color, float alpha, boolean embossed, float shadowAlpha) {
            this.sdf = sdf;
            this.color = color;
            this.alpha = alpha;
            this.embossed = embossed;
            this.shadowAlpha = shadowAlpha;
        }
        public static GlyphLayer white(SDF sdf) {
            return new GlyphLayer(sdf, new RGB(1f, 1f, 1f), 0.96f, true, 0.22f);
        }
        public static GlyphLayer softWhite(SDF sdf, float alpha) {
            return new GlyphLayer(sdf, new RGB(1f, 1f, 1f), alpha, true, 0.16f);
        }
        public static GlyphLayer dark(SDF sdf, int hex) {
            return new GlyphLayer(sdf, RGB.hex(hex), 0.88f, false, 0.08f);
        }
        public static GlyphLayer tinted(SDF sdf, int hex, float alpha) {
            return new GlyphLayer(sdf, RGB.hex(hex), alpha, true, 0.18f);
        }
    }

    /** Custom optional overlay callback (e.g. crisp date typography on calendar icons). */
    @FunctionalInterface
    public interface TextOverlay {
        void draw(Graphics2D g, int size);
    }

    /** Full icon recipe describing overlapping back shapes, frosted glass shapes, and glyphs. */
    public static final class IconSpec {
        public final java.util.List<BackLayer> backs = new java.util.ArrayList<>();
        public final java.util.List<GlassLayer> glasses = new java.util.ArrayList<>();
        public final java.util.List<BackLayer> frontAccents = new java.util.ArrayList<>();
        public final java.util.List<GlyphLayer> glyphs = new java.util.ArrayList<>();
        public final java.util.List<TextOverlay> overlays = new java.util.ArrayList<>();
        public float shadowOffsetY = 0.058f;
        public float shadowBlur = 0.085f;
        public float shadowAlpha = 0.20f;
        public long seed = 1337L;
        public boolean blurIncludesAccents = false;

        public IconSpec back(BackLayer b) { backs.add(b); return this; }
        public IconSpec glass(GlassLayer g) { glasses.add(g); return this; }
        public IconSpec accent(BackLayer a) { frontAccents.add(a); return this; }
        public IconSpec glyph(GlyphLayer gl) { glyphs.add(gl); return this; }
        public IconSpec text(TextOverlay ov) { overlays.add(ov); return this; }
        public IconSpec seed(long s) { this.seed = s; return this; }
        public IconSpec shadow(float offY, float blur, float alpha) {
            this.shadowOffsetY = offY; this.shadowBlur = blur; this.shadowAlpha = alpha; return this;
        }
    }

    // ==================== RENDERER ====================

    public static BufferedImage render(IconSpec spec, int size) {
        final int n = size * size;
        // Premultiplied float RGBA buffers
        float[] backR = new float[n], backG = new float[n], backB = new float[n], backA = new float[n];
        float[] glowR = new float[n], glowG = new float[n], glowB = new float[n], glowA = new float[n];
        float[] shadMask = new float[n];

        final float px = 2.0f / size; // pixel size in [-1, 1] coords
        final float eps = px * 0.85f;

        // Normalized studio directional lights
        final float lx = -0.40f, ly = -0.58f, lz = 0.71f;
        final float l2x = 0.56f, l2y = 0.42f, l2z = 0.71f;

        // 1. Render back colored 3D inflated layers & collect shadow/glow masks
        for (BackLayer bl : spec.backs) {
            float rad = (float) Math.toRadians(bl.gradAngleDeg);
            float gx = (float) Math.cos(rad);
            float gy = (float) Math.sin(rad);
            for (int iy = 0; iy < size; iy++) {
                float y = ((iy + 0.5f) / size) * 2f - 1f;
                int row = iy * size;
                for (int ix = 0; ix < size; ix++) {
                    float x = ((ix + 0.5f) / size) * 2f - 1f;
                    float d = bl.sdf.eval(x, y);
                    // Shadow contribution
                    if (d < 0.08f) {
                        int idx = row + ix;
                        float sa = smoothstep(0.02f, -0.02f, d);
                        if (sa > shadMask[idx]) shadMask[idx] = sa;
                    }
                    // Colored ambient glow contribution
                    if (bl.glowStrength > 0f && d < 0.28f) {
                        int idx = row + ix;
                        float ga = smoothstep(0.24f, -0.02f, d) * bl.glowStrength * bl.alpha;
                        float ggt = clamp01(0.5f + 0.85f * (x * gx + y * gy));
                        RGB gc = RGB.lerp(bl.colorA, bl.colorB, ggt);
                        glowR[idx] = Math.max(glowR[idx], gc.r * ga);
                        glowG[idx] = Math.max(glowG[idx], gc.g * ga);
                        glowB[idx] = Math.max(glowB[idx], gc.b * ga);
                        glowA[idx] = Math.max(glowA[idx], ga);
                    }
                    float cov = smoothstep(px * 0.75f, -px * 0.75f, d);
                    if (cov <= 0.0005f) continue;

                    // Compute 3D pillow inflation normal
                    float dL = bl.sdf.eval(x - eps, y);
                    float dR = bl.sdf.eval(x + eps, y);
                    float dU = bl.sdf.eval(x, y - eps);
                    float dD = bl.sdf.eval(x, y + eps);

                    float hL = pillowHeight(dL, bl.inflateR);
                    float hR = pillowHeight(dR, bl.inflateR);
                    float hU = pillowHeight(dU, bl.inflateR);
                    float hD = pillowHeight(dD, bl.inflateR);

                    float nx = -(hR - hL) / (2f * eps) * 0.36f;
                    float ny = -(hD - hU) / (2f * eps) * 0.36f;
                    float nz = 1.0f;
                    float nlen = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
                    nx /= nlen; ny /= nlen; nz /= nlen;

                    float gt = clamp01(0.5f + 0.82f * (x * gx + y * gy));
                    RGB base = RGB.lerp(bl.colorA, bl.colorB, gt);

                    // Studio shading: soft key + cool bounce + subtle subsurface rim
                    float ndl = Math.max(0f, nx * lx + ny * ly + nz * lz);
                    float ndl2 = Math.max(0f, nx * l2x + ny * l2y + nz * l2z);
                    float fresnel = (float) Math.pow(1f - clamp01(nz), 2.3f);

                    // Soft dome highlight inside shape
                    float dome = clamp01(1f + d * 1.4f);
                    float diff = 0.80f + 0.25f * ndl + 0.07f * ndl2;
                    // Blinn-Phong specular with half-vector (view = 0,0,1)
                    float hx = lx, hy = ly, hz = lz + 1f;
                    float hlen = (float) Math.sqrt(hx * hx + hy * hy + hz * hz);
                    float ndh = Math.max(0f, (nx * hx + ny * hy + nz * hz) / hlen);
                    float specVal = (float) Math.pow(ndh, 22f) * bl.sheen;
                    float specBroad = (float) Math.pow(ndh, 4.5f) * 0.14f;

                    // Soft subsurface glow lift near edges
                    float sss = (float) Math.exp(Math.min(0f, d) * 16f) * 0.13f;

                    float r = base.r * diff + specVal + specBroad + sss * (base.r * 0.7f + 0.3f) + fresnel * 0.28f;
                    float g = base.g * diff + specVal + specBroad + sss * (base.g * 0.7f + 0.3f) + fresnel * 0.28f;
                    float b = base.b * diff + specVal + specBroad + sss * (base.b * 0.7f + 0.3f) + fresnel * 0.30f;

                    // Soft inner contact darkening slightly near bottom
                    float ao = 1f - 0.08f * (1f - dome) * clamp01((y + 0.6f) * 0.7f);
                    r = clamp01(r * ao);
                    g = clamp01(g * ao);
                    b = clamp01(b * ao);

                    float a = cov * bl.alpha;
                    int idx = row + ix;
                    overPremul(backR, backG, backB, backA, idx, r, g, b, a);
                }
            }
        }

        // Collect glass shadow masks as well
        for (GlassLayer gl : spec.glasses) {
            for (int iy = 0; iy < size; iy++) {
                float y = ((iy + 0.5f) / size) * 2f - 1f;
                int row = iy * size;
                for (int ix = 0; ix < size; ix++) {
                    float x = ((ix + 0.5f) / size) * 2f - 1f;
                    float d = gl.sdf.eval(x, y);
                    if (d < 0.08f) {
                        int idx = row + ix;
                        float sa = smoothstep(0.02f, -0.02f, d);
                        if (sa > shadMask[idx]) shadMask[idx] = sa;
                    }
                }
            }
        }

        // 2. Build multi-scale blurred buffers of the back colored layers for REAL frosted refraction!
        //    blurTight: soft recognizable bleed near edges
        //    blurWide: dreamy diffused pastel color cloud inside frosted glass
        float[] tightR = backR.clone(), tightG = backG.clone(), tightB = backB.clone(), tightA = backA.clone();
        float[] wideR  = backR.clone(), wideG  = backG.clone(), wideB  = backB.clone(), wideA  = backA.clone();
        int rTight = Math.max(4, Math.round(size * 0.032f));
        int rWide  = Math.max(8, Math.round(size * 0.082f));
        boxBlurRGBA(tightR, tightG, tightB, tightA, size, rTight, 2);
        boxBlurRGBA(wideR,  wideG,  wideB,  wideA,  size, rWide,  3);

        // 3. Soft shadow & ambient glow compositing onto final canvas
        int rShad = Math.max(6, Math.round(size * spec.shadowBlur * 0.65f));
        float[] shBlur = shiftAndBlurMask(shadMask, size, 0, Math.round(size * spec.shadowOffsetY), rShad, 3);
        int rGlow = Math.max(8, Math.round(size * 0.088f));
        boxBlurRGBA(glowR, glowG, glowB, glowA, size, rGlow, 2);

        float[] outR = new float[n], outG = new float[n], outB = new float[n], outA = new float[n];
        // Neutral cool-slate ambient shadow (matches references 1-5)
        for (int i = 0; i < n; i++) {
            float sa = clamp01(shBlur[i] * spec.shadowAlpha);
            if (sa > 0.0005f) {
                overPremul(outR, outG, outB, outA, i, 0.14f, 0.17f, 0.25f, sa);
            }
            float ga = clamp01(glowA[i] * 0.44f);
            if (ga > 0.0005f) {
                float gr = glowA[i] > 0.001f ? clamp01(glowR[i] / glowA[i]) : 0f;
                float gg = glowA[i] > 0.001f ? clamp01(glowG[i] / glowA[i]) : 0f;
                float gb = glowA[i] > 0.001f ? clamp01(glowB[i] / glowA[i]) : 0f;
                overPremul(outR, outG, outB, outA, i, gr, gg, gb, ga);
            }
            // Composite crisp back colored shapes on top of shadow & glow
            if (backA[i] > 0.0005f) {
                float ia = 1f - backA[i];
                outR[i] = backR[i] + outR[i] * ia;
                outG[i] = backG[i] + outG[i] * ia;
                outB[i] = backB[i] + outB[i] * ia;
                outA[i] = backA[i] + outA[i] * ia;
            }
        }

        // 4. Composite milky translucent FROSTED GLASS front layers!
        //    Each glass layer refracts & blurs everything currently behind it.
        int glassIdx = 0;
        for (GlassLayer gl : spec.glasses) {
            // If stacking multiple glass layers, re-blur current back so upper glass frosts lower glass too
            float[] srcTightR = tightR, srcTightG = tightG, srcTightB = tightB, srcTightA = tightA;
            float[] srcWideR = wideR, srcWideG = wideG, srcWideB = wideB, srcWideA = wideA;
            if (glassIdx > 0) {
                srcTightR = outR.clone(); srcTightG = outG.clone(); srcTightB = outB.clone(); srcTightA = outA.clone();
                srcWideR  = outR.clone(); srcWideG  = outG.clone(); srcWideB  = outB.clone(); srcWideA  = outA.clone();
                boxBlurRGBA(srcTightR, srcTightG, srcTightB, srcTightA, size, rTight, 2);
                boxBlurRGBA(srcWideR,  srcWideG,  srcWideB,  srcWideA,  size, rWide,  3);
            }
            glassIdx++;

            for (int iy = 0; iy < size; iy++) {
                float y = ((iy + 0.5f) / size) * 2f - 1f;
                int row = iy * size;
                for (int ix = 0; ix < size; ix++) {
                    float x = ((ix + 0.5f) / size) * 2f - 1f;
                    float d = gl.sdf.eval(x, y);
                    float cov = smoothstep(px * 0.8f, -px * 0.8f, d);
                    if (cov <= 0.0005f) continue;

                    // 3D inflated pillow normal from SDF
                    float dL = gl.sdf.eval(x - eps, y);
                    float dR = gl.sdf.eval(x + eps, y);
                    float dU = gl.sdf.eval(x, y - eps);
                    float dD = gl.sdf.eval(x, y + eps);

                    float hL = pillowHeight(dL, gl.inflateR);
                    float hR = pillowHeight(dR, gl.inflateR);
                    float hU = pillowHeight(dU, gl.inflateR);
                    float hD = pillowHeight(dD, gl.inflateR);

                    float nx = -(hR - hL) / (2f * eps) * 0.42f;
                    float ny = -(hD - hU) / (2f * eps) * 0.42f;
                    float nz = 1.0f;
                    float nlen = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
                    nx /= nlen; ny /= nlen; nz /= nlen;

                    // Snell-like frosted refraction offset with ultra-subtle chromatic dispersion
                    float refrPx = gl.refraction * size * 0.5f;
                    float disp = 0.22f * refrPx;
                    float sx = ix - nx * refrPx;
                    float sy = iy - ny * refrPx;

                    float trR = sampleBilinear(srcTightR, size, sx - nx * disp, sy - ny * disp);
                    float trG = sampleBilinear(srcTightG, size, sx, sy);
                    float trB = sampleBilinear(srcTightB, size, sx + nx * disp, sy + ny * disp);
                    float trA = sampleBilinear(srcTightA, size, sx, sy);

                    float wrR = sampleBilinear(srcWideR, size, sx - nx * disp, sy - ny * disp);
                    float wrG = sampleBilinear(srcWideG, size, sx, sy);
                    float wrB = sampleBilinear(srcWideB, size, sx + nx * disp, sy + ny * disp);
                    float wrA = sampleBilinear(srcWideA, size, sx, sy);

                    // Blend wide creamy diffusion + tighter inner edge bleed
                    float brR = (wrR * 0.68f + trR * 0.32f);
                    float brG = (wrG * 0.68f + trG * 0.32f);
                    float brB = (wrB * 0.68f + trB * 0.32f);
                    float brA = (wrA * 0.68f + trA * 0.32f);

                    // Unpremultiply blurred color for rich pastel transmission (never muddy gray!)
                    float bleedMask = clamp01(brA * gl.frostAmount);
                    float bleedR = brA > 0.01f ? clamp01(brR / brA) : gl.tint.r;
                    float bleedG = brA > 0.01f ? clamp01(brG / brA) : gl.tint.g;
                    float bleedB = brA > 0.01f ? clamp01(brB / brA) : gl.tint.b;
                    // Boost pastel luminosity slightly inside milky frosted glass
                    bleedR = clamp01(bleedR * 1.06f + 0.08f);
                    bleedG = clamp01(bleedG * 1.06f + 0.08f);
                    bleedB = clamp01(bleedB * 1.06f + 0.08f);

                    // Subtle milky translucent frosted base gradient (brighter top-left, gently cooler bottom-right)
                    float topLeftGrad = clamp01(0.55f - 0.32f * x - 0.38f * y);
                    float baseR = gl.tint.r * (0.91f + 0.11f * topLeftGrad);
                    float baseG = gl.tint.g * (0.92f + 0.10f * topLeftGrad);
                    float baseB = gl.tint.b * (0.95f + 0.07f * topLeftGrad);

                    // Diffuse back color THROUGH the milky glass!
                    float mixAmt = clamp01(bleedMask * 0.78f);
                    float gR = baseR * (1f - mixAmt) + bleedR * mixAmt;
                    float gG = baseG * (1f - mixAmt) + bleedG * mixAmt;
                    float gB = baseB * (1f - mixAmt) + bleedB * mixAmt;

                    // Subtle studio 3D pillow shading on frosted surface
                    float ndl = Math.max(0f, nx * lx + ny * ly + nz * lz);
                    float ndl2 = Math.max(0f, nx * l2x + ny * l2y + nz * l2z);
                    float pillowShade = 0.89f + 0.14f * ndl + 0.04f * ndl2;
                    gR *= pillowShade; gG *= pillowShade; gB *= pillowShade;

                    // Broad softbox specular sheen
                    float hx = lx, hy = ly, hz = lz + 1f;
                    float hlen = (float) Math.sqrt(hx * hx + hy * hy + hz * hz);
                    float ndh = Math.max(0f, (nx * hx + ny * hy + nz * hz) / hlen);
                    float specTight = (float) Math.pow(ndh, 30f) * gl.sheen * 0.65f;
                    float specSoft  = (float) Math.pow(ndh, 3.6f) * gl.sheen * 0.34f;

                    // Crisp delicate Fresnel edge rim highlight (keeps icon luminous on dark & light!)
                    float edgeBand = (float) Math.exp(Math.min(0f, d) * 66f);       // thin outer rim
                    float edgeGlow = (float) Math.exp(Math.min(0f, d) * 16f);       // soft inner bevel
                    float fresnel  = (float) Math.pow(1f - clamp01(nz), 2.1f);
                    float rimLightDir = 0.58f + 0.42f * clamp01(-nx * 0.6f - ny * 0.75f + 0.35f);
                    float rim = (edgeBand * 0.72f * rimLightDir + edgeGlow * 0.20f * fresnel) * gl.rimStrength;

                    // Subtle bottom-right internal refraction warmth/depth line
                    float innerShade = edgeGlow * clamp01(nx * 0.5f + ny * 0.7f) * 0.08f;

                    // Gentle satin frost modulation (low-entropy for crisp PNG compression & silky look)
                    float satin = (float) Math.sin((x * 3.1f + y * 2.7f) * 1.4f) * 0.004f;

                    float finalR = clamp01(gR + specTight + specSoft + rim + satin - innerShade);
                    float finalG = clamp01(gG + specTight + specSoft + rim + satin - innerShade);
                    float finalB = clamp01(gB + specTight + specSoft + rim * 1.03f + satin - innerShade * 0.6f);

                    // Translucent alpha: slightly denser where milk/rim/bleed sits, softly translucent center
                    float glassA = clamp01(gl.milkAlpha + bleedMask * 0.16f + rim * 0.24f + specTight * 0.18f);
                    float a = cov * glassA;

                    // Composite frosted glass over existing canvas (preserves crisp glass transparency!)
                    int idx = row + ix;
                    overPremul(outR, outG, outB, outA, idx, finalR, finalG, finalB, a);
                }
            }
        }

        // 5. Optional crisp small front accents (e.g., binder rings, floating badge dot, lens gem)
        for (BackLayer fa : spec.frontAccents) {
            float rad = (float) Math.toRadians(fa.gradAngleDeg);
            float gx = (float) Math.cos(rad);
            float gy = (float) Math.sin(rad);
            for (int iy = 0; iy < size; iy++) {
                float y = ((iy + 0.5f) / size) * 2f - 1f;
                int row = iy * size;
                for (int ix = 0; ix < size; ix++) {
                    float x = ((ix + 0.5f) / size) * 2f - 1f;
                    float d = fa.sdf.eval(x, y);
                    float cov = smoothstep(px * 0.75f, -px * 0.75f, d);
                    if (cov <= 0.0005f) continue;

                    float dL = fa.sdf.eval(x - eps, y);
                    float dR = fa.sdf.eval(x + eps, y);
                    float dU = fa.sdf.eval(x, y - eps);
                    float dD = fa.sdf.eval(x, y + eps);

                    float hL = pillowHeight(dL, fa.inflateR);
                    float hR = pillowHeight(dR, fa.inflateR);
                    float hU = pillowHeight(dU, fa.inflateR);
                    float hD = pillowHeight(dD, fa.inflateR);

                    float nx = -(hR - hL) / (2f * eps) * 0.36f;
                    float ny = -(hD - hU) / (2f * eps) * 0.36f;
                    float nz = 1.0f;
                    float nlen = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
                    nx /= nlen; ny /= nlen; nz /= nlen;

                    float gt = clamp01(0.5f + 0.85f * (x * gx + y * gy));
                    RGB base = RGB.lerp(fa.colorA, fa.colorB, gt);
                    float ndl = Math.max(0f, nx * lx + ny * ly + nz * lz);
                    float hx = lx, hy = ly, hz = lz + 1f;
                    float hlen = (float) Math.sqrt(hx * hx + hy * hy + hz * hz);
                    float ndh = Math.max(0f, (nx * hx + ny * hy + nz * hz) / hlen);
                    float specP = (float) Math.pow(ndh, 24f) * fa.sheen;
                    float fresnel = (float) Math.pow(1f - clamp01(nz), 2.2f) * 0.25f;

                    float r = clamp01(base.r * (0.76f + 0.30f * ndl) + specP + fresnel);
                    float g = clamp01(base.g * (0.76f + 0.30f * ndl) + specP + fresnel);
                    float b = clamp01(base.b * (0.76f + 0.30f * ndl) + specP + fresnel);
                    overPremul(outR, outG, outB, outA, row + ix, r, g, b, cov * fa.alpha);
                }
            }
        }

        // 6. Crisp embossed / milk-white inner glyph details
        for (GlyphLayer gl : spec.glyphs) {
            float shOff = 0.012f;
            for (int iy = 0; iy < size; iy++) {
                float y = ((iy + 0.5f) / size) * 2f - 1f;
                int row = iy * size;
                for (int ix = 0; ix < size; ix++) {
                    float x = ((ix + 0.5f) / size) * 2f - 1f;
                    int idx = row + ix;
                    if (gl.shadowAlpha > 0f) {
                        float ds = gl.sdf.eval(x, y - shOff);
                        float scov = smoothstep(0.032f, -0.008f, ds) * gl.shadowAlpha * gl.alpha;
                        if (scov > 0.001f) {
                            overPremul(outR, outG, outB, outA, idx, 0.12f, 0.14f, 0.22f, scov);
                        }
                    }
                    float d = gl.sdf.eval(x, y);
                    float cov = smoothstep(px * 0.8f, -px * 0.8f, d);
                    if (cov <= 0.0005f) continue;

                    float r = gl.color.r, g = gl.color.g, b = gl.color.b;
                    if (gl.embossed) {
                        float shade = clamp01(1.0f - (y + 0.2f) * 0.08f);
                        r = clamp01(r * shade + 0.04f);
                        g = clamp01(g * shade + 0.04f);
                        b = clamp01(b * shade + 0.05f);
                    }
                    overPremul(outR, outG, outB, outA, idx, r, g, b, cov * gl.alpha);
                }
            }
        }

        // Convert premultiplied float buffers to ARGB BufferedImage
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        int[] pixels = new int[n];
        for (int i = 0; i < n; i++) {
            float a = clamp01(outA[i]);
            if (a <= 0.0004f) {
                pixels[i] = 0;
                continue;
            }
            int ai = Math.round(a * 255f);
            int ri = Math.round(clamp01(outR[i] / a) * 255f);
            int gi = Math.round(clamp01(outG[i] / a) * 255f);
            int bi = Math.round(clamp01(outB[i] / a) * 255f);
            pixels[i] = (ai << 24) | (ri << 16) | (gi << 8) | bi;
        }
        img.setRGB(0, 0, size, size, pixels, 0, size);

        // Optional crisp vector/text overlays (e.g., Calendar date)
        if (!spec.overlays.isEmpty()) {
            Graphics2D g2 = img.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            for (TextOverlay ov : spec.overlays) {
                ov.draw(g2, size);
            }
            g2.dispose();
        }
        return img;
    }

    public static void savePng(BufferedImage img, File file) throws Exception {
        file.getParentFile().mkdirs();
        ImageIO.write(img, "PNG", file);
    }

    // ==================== SDF PRIMITIVES ====================

    public static float sdCircle(float x, float y, float cx, float cy, float r) {
        float dx = x - cx, dy = y - cy;
        return (float) Math.sqrt(dx * dx + dy * dy) - r;
    }

    public static float sdEllipseApprox(float x, float y, float cx, float cy, float rx, float ry) {
        float dx = (x - cx) / rx, dy = (y - cy) / ry;
        float k0 = (float) Math.sqrt(dx * dx + dy * dy);
        if (k0 < 1e-5f) return -Math.min(rx, ry);
        float dx2 = dx / rx, dy2 = dy / ry;
        float k1 = (float) Math.sqrt(dx2 * dx2 + dy2 * dy2);
        return k0 * (k0 - 1f) / k1;
    }

    public static float sdRoundBox(float x, float y, float cx, float cy, float hx, float hy, float r) {
        float qx = Math.abs(x - cx) - (hx - r);
        float qy = Math.abs(y - cy) - (hy - r);
        float ox = Math.max(qx, 0f), oy = Math.max(qy, 0f);
        return (float) Math.sqrt(ox * ox + oy * oy) + Math.min(Math.max(qx, qy), 0f) - r;
    }

    public static float sdRotRoundBox(float x, float y, float cx, float cy, float hx, float hy, float r, float deg) {
        float rad = (float) Math.toRadians(-deg);
        float c = (float) Math.cos(rad), s = (float) Math.sin(rad);
        float dx = x - cx, dy = y - cy;
        float rx = dx * c - dy * s;
        float ry = dx * s + dy * c;
        return sdRoundBox(rx, ry, 0f, 0f, hx, hy, r);
    }

    public static float sdCapsule(float x, float y, float ax, float ay, float bx, float by, float r) {
        float pax = x - ax, pay = y - ay;
        float bax = bx - ax, bay = by - ay;
        float denom = bax * bax + bay * bay;
        float h = denom > 1e-7f ? clamp01((pax * bax + pay * bay) / denom) : 0f;
        float dx = pax - bax * h, dy = pay - bay * h;
        return (float) Math.sqrt(dx * dx + dy * dy) - r;
    }

    /** Equilateral / general triangle SDF with rounded corner offset r. */
    public static float sdTriangle(float px, float py, float ax, float ay, float bx, float by, float cx, float cy, float r) {
        float e0x = bx - ax, e0y = by - ay;
        float e1x = cx - bx, e1y = cy - by;
        float e2x = ax - cx, e2y = ay - cy;
        float v0x = px - ax, v0y = py - ay;
        float v1x = px - bx, v1y = py - by;
        float v2x = px - cx, v2y = py - cy;
        float t0 = clamp01((v0x * e0x + v0y * e0y) / (e0x * e0x + e0y * e0y));
        float t1 = clamp01((v1x * e1x + v1y * e1y) / (e1x * e1x + e1y * e1y));
        float t2 = clamp01((v2x * e2x + v2y * e2y) / (e2x * e2x + e2y * e2y));
        float pq0x = v0x - e0x * t0, pq0y = v0y - e0y * t0;
        float pq1x = v1x - e1x * t1, pq1y = v1y - e1y * t1;
        float pq2x = v2x - e2x * t2, pq2y = v2y - e2y * t2;
        float s = Math.signum(e0x * e2y - e0y * e2x);
        float d0 = pq0x * pq0x + pq0y * pq0y;
        float d1 = pq1x * pq1x + pq1y * pq1y;
        float d2 = pq2x * pq2x + pq2y * pq2y;
        float c0 = s * (v0x * e0y - v0y * e0x);
        float c1 = s * (v1x * e1y - v1y * e1x);
        float c2 = s * (v2x * e2y - v2y * e2x);
        float minD = Math.min(d0, Math.min(d1, d2));
        float minC = Math.min(c0, Math.min(c1, c2));
        return -(float) Math.sqrt(minD) * Math.signum(minC) - r;
    }

    /** Regular polygon (hexagon, pentagon, octagon, diamond) with corner rounding r. */
    public static float sdPolygon(float px, float py, float cx, float cy, float radius, int sides, float rotDeg, float roundR) {
        float x = px - cx, y = py - cy;
        float ang = (float) Math.toRadians(-rotDeg);
        float ca = (float) Math.cos(ang), sa = (float) Math.sin(ang);
        float rx = x * ca - y * sa;
        float ry = x * sa + y * ca;
        float an = (float) (Math.PI / sides);
        float acsX = (float) Math.cos(an), acsY = (float) Math.sin(an);
        float theta = (float) Math.atan2(ry, rx);
        float bn = mod(theta, 2f * an) - an;
        float plen = (float) Math.sqrt(rx * rx + ry * ry);
        float qx = plen * (float) Math.cos(bn);
        float qy = Math.abs(plen * (float) Math.sin(bn));
        qx -= radius * acsX;
        qy += Math.max(-qy, -radius * acsY);
        // Accurate regular n-gon SDF
        float r0 = radius - roundR;
        float ex = r0 * acsX;
        float ey = r0 * acsY;
        float vx = plen * (float) Math.cos(bn) - ex;
        float vy = Math.abs(plen * (float) Math.sin(bn)) - Math.min(Math.abs(plen * (float) Math.sin(bn)), ey);
        return (float) Math.sqrt(vx * vx + vy * vy) * Math.signum(vx) - roundR;
    }

    /** Organic heart shape centered at (cx, cy). */
    public static float sdHeart(float px, float py, float cx, float cy, float scale, float rotDeg) {
        float dx = (px - cx), dy = (py - cy);
        float rad = (float) Math.toRadians(-rotDeg);
        float c = (float) Math.cos(rad), s = (float) Math.sin(rad);
        float x = Math.abs((dx * c - dy * s) / scale);
        float y = (-(dx * s + dy * c) / scale) + 0.56f;
        float d;
        if (y + x > 1.0f) {
            float tx = x - 0.25f, ty = y - 0.75f;
            d = (float) Math.sqrt(tx * tx + ty * ty) - 0.3535534f;
        } else {
            float ty = y - 1.0f;
            float d1 = x * x + ty * ty;
            float m = 0.5f * Math.max(x + y, 0.0f);
            float d2 = (x - m) * (x - m) + (y - m) * (y - m);
            d = (float) Math.sqrt(Math.min(d1, d2)) * Math.signum(x - y);
        }
        return d * scale;
    }

    /** Soft 5-point (or n-point) star SDF. */
    public static float sdStar(float px, float py, float cx, float cy, float outerR, float innerRatio, int points, float roundR) {
        float x = px - cx, y = py - cy;
        float an = (float) (Math.PI / points);
        float theta = (float) Math.atan2(x, -y);
        float bn = mod(theta + an, 2f * an) - an;
        float len = (float) Math.sqrt(x * x + y * y);
        float ax = (float) Math.abs(Math.sin(bn)) * len;
        float ay = (float) Math.cos(bn) * len;
        float r1 = outerR - roundR;
        float r2 = r1 * innerRatio;
        float vx = r2 * (float) Math.sin(an);
        float vy = r2 * (float) Math.cos(an);
        return sdCapsule(ax, ay, 0f, r1, vx, vy, 0f) *
            ((cross(vx - 0f, vy - r1, ax - 0f, ay - r1) > 0f) ? 1f : -1f) - roundR;
    }

    private static float cross(float ax, float ay, float bx, float by) { return ax * by - ay * bx; }

    /** Rounded ring (annulus) SDF. */
    public static float sdRing(float x, float y, float cx, float cy, float radius, float thickness) {
        return Math.abs(sdCircle(x, y, cx, cy, 0f) - radius) - thickness;
    }

    /** Circular arc SDF centered at (cx, cy), angle center & half-span in degrees. */
    public static float sdArc(float px, float py, float cx, float cy, float radius, float halfThick, float startDeg, float endDeg) {
        float mid = (float) Math.toRadians((startDeg + endDeg) * 0.5f);
        float ap = (float) Math.toRadians(Math.abs(endDeg - startDeg) * 0.5f);
        float dx = px - cx, dy = py - cy;
        float c = (float) Math.cos(-mid), s = (float) Math.sin(-mid);
        // Rotate so arc midpoint sits along -Y (angle 0 in rotated frame pointing right then flip)
        float rx = dx * c - dy * s;
        float ry = dx * s + dy * c;
        float r = (float) Math.sqrt(rx * rx + ry * ry);
        float a = (float) Math.abs(Math.atan2(ry, rx));
        if (a <= ap) return Math.abs(r - radius) - halfThick;
        float ex = radius * (float) Math.cos(ap);
        float ey = radius * (float) Math.sin(ap);
        float qx = rx - ex, qy = Math.abs(ry) - ey;
        return (float) Math.sqrt(qx * qx + qy * qy) - halfThick;
    }

    /** Teardrop / map pin silhouette pointing down. */
    public static float sdMapPin(float x, float y, float cx, float cy, float r) {
        float circle = sdCircle(x, y, cx, cy - r * 0.22f, r);
        float tip = sdTriangle(x, y,
            cx - r * 0.86f, cy + r * 0.14f,
            cx + r * 0.86f, cy + r * 0.14f,
            cx, cy + r * 1.48f, r * 0.18f);
        return smin(circle, tip, r * 0.24f);
    }

    /** Speech bubble with tail pointing bottom-left or bottom-right. */
    public static float sdSpeechBubble(float x, float y, float cx, float cy, float hx, float hy, float r, boolean tailRight) {
        float body = sdRoundBox(x, y, cx, cy, hx, hy, r);
        float s = tailRight ? 1f : -1f;
        float tail = sdTriangle(x, y,
            cx + s * hx * 0.30f, cy + hy * 0.56f,
            cx + s * hx * 0.72f, cy + hy * 0.44f,
            cx + s * hx * 0.84f, cy + hy * 1.18f,
            0.032f);
        return smin(body, tail, 0.045f);
    }

    /** Fluffy organic cloud silhouette matching Image 3 & Image 5. */
    public static float sdCloud(float x, float y, float cx, float cy, float s) {
        float base = sdRoundBox(x, y, cx, cy + 0.10f * s, 0.44f * s, 0.18f * s, 0.17f * s);
        float c1 = sdCircle(x, y, cx - 0.16f * s, cy - 0.02f * s, 0.24f * s);
        float c2 = sdCircle(x, y, cx + 0.14f * s, cy - 0.07f * s, 0.20f * s);
        float c3 = sdCircle(x, y, cx + 0.28f * s, cy + 0.08f * s, 0.17f * s);
        return smin(smin(base, c1, 0.06f * s), smin(c2, c3, 0.06f * s), 0.05f * s);
    }

    /** Folder tab back shape. */
    public static float sdFolderBack(float x, float y, float cx, float cy, float hx, float hy) {
        float body = sdRoundBox(x, y, cx, cy + hy * 0.06f, hx, hy * 0.86f, 0.09f);
        float tab  = sdRoundBox(x, y, cx - hx * 0.44f, cy - hy * 0.68f, hx * 0.46f, hy * 0.30f, 0.09f);
        return smin(body, tab, 0.05f);
    }

    /** Person silhouette (head + plush rounded shoulder dome). */
    public static float sdPerson(float x, float y, float cx, float cy, float s) {
        float head = sdCircle(x, y, cx, cy - 0.24f * s, 0.18f * s);
        float dome = sdRoundBox(x, y, cx, cy + 0.26f * s, 0.33f * s, 0.29f * s, 0.28f * s);
        float flatBottom = (y - (cy + 0.35f * s));
        float shoulders = smax(dome, flatBottom, 0.05f * s);
        return Math.min(head, shoulders);
    }

    /** Rounded ribbon notch for award / bookmark badges. */
    public static float sdBookmark(float x, float y, float cx, float cy, float hx, float hy, float r) {
        float body = sdRoundBox(x, y, cx, cy, hx, hy, r);
        float notch = sdTriangle(x, y,
            cx - hx * 0.72f, cy + hy * 1.15f,
            cx + hx * 0.72f, cy + hy * 1.15f,
            cx, cy + hy * 0.38f, 0.06f);
        return smax(body, -notch, 0.04f);
    }

    /** Gear silhouette with n soft rounded teeth and optional center hole. */
    public static float sdGear(float x, float y, float cx, float cy, float r, int teeth, float holeR) {
        float dx = x - cx, dy = y - cy;
        float dist = (float) Math.sqrt(dx * dx + dy * dy);
        float ang = (float) Math.atan2(dy, dx);
        float tooth = (float) Math.cos(ang * teeth);
        // Soft sinusoidal rounded teeth
        float profile = r * (0.82f + 0.18f * (float) Math.tanh(tooth * 2.1f));
        float outer = dist - profile;
        return holeR > 0f ? Math.max(outer, -(dist - holeR)) : outer;
    }

    /** Shield silhouette. */
    public static float sdShield(float x, float y, float cx, float cy, float w, float h) {
        float top = sdRoundBox(x, y, cx, cy - h * 0.22f, w, h * 0.54f, 0.12f);
        float bot = sdTriangle(x, y,
            cx - w * 0.96f, cy - h * 0.02f,
            cx + w * 0.96f, cy - h * 0.02f,
            cx, cy + h * 0.94f, 0.14f);
        return smin(top, bot, 0.08f);
    }

    /** Leaf / organic droplet silhouette. */
    public static float sdDroplet(float x, float y, float cx, float cy, float r) {
        float ball = sdCircle(x, y, cx, cy + r * 0.22f, r * 0.85f);
        float tip = sdTriangle(x, y,
            cx - r * 0.72f, cy + r * 0.06f,
            cx + r * 0.72f, cy + r * 0.06f,
            cx, cy - r * 1.32f, r * 0.16f);
        return smin(ball, tip, r * 0.22f);
    }

    /** Polynomial smooth union for buttery organic 3D blending. */
    public static float smin(float a, float b, float k) {
        if (k <= 0f) return Math.min(a, b);
        float h = clamp01(0.5f + 0.5f * (b - a) / k);
        return b * (1f - h) + a * h - k * h * (1f - h);
    }

    /** Polynomial smooth subtraction/intersection. */
    public static float smax(float a, float b, float k) {
        return -smin(-a, -b, k);
    }

    public static float sdUnion(SDF... shapes) {
        throw new UnsupportedOperationException();
    }

    public static SDF union(SDF... shapes) {
        return (x, y) -> {
            float m = Float.POSITIVE_INFINITY;
            for (SDF s : shapes) {
                float d = s.eval(x, y);
                if (d < m) m = d;
            }
            return m;
        };
    }

    public static SDF smoothUnion(float k, SDF... shapes) {
        return (x, y) -> {
            float m = shapes[0].eval(x, y);
            for (int i = 1; i < shapes.length; i++) {
                m = smin(m, shapes[i].eval(x, y), k);
            }
            return m;
        };
    }

    public static SDF subtract(SDF base, SDF cut) {
        return (x, y) -> Math.max(base.eval(x, y), -cut.eval(x, y));
    }

    public static SDF smoothSubtract(SDF base, SDF cut, float k) {
        return (x, y) -> smax(base.eval(x, y), -cut.eval(x, y), k);
    }

    public static SDF intersect(SDF a, SDF b) {
        return (x, y) -> Math.max(a.eval(x, y), b.eval(x, y));
    }

    // ==================== INTERNAL MATH & BLUR ====================

    private static float pillowHeight(float d, float r) {
        float t = clamp01(-d / Math.max(0.01f, r));
        float u = 1f - t;
        return (float) Math.sqrt(Math.max(0f, 1f - u * u));
    }

    private static void overPremul(float[] r, float[] g, float[] b, float[] a,
                                   int idx, float sr, float sg, float sb, float sa) {
        if (sa <= 0f) return;
        float inv = 1f - sa;
        r[idx] = sr * sa + r[idx] * inv;
        g[idx] = sg * sa + g[idx] * inv;
        b[idx] = sb * sa + b[idx] * inv;
        a[idx] = sa + a[idx] * inv;
    }

    private static float sampleBilinear(float[] buf, int size, float x, float y) {
        if (x < 0f) x = 0f; else if (x > size - 1.001f) x = size - 1.001f;
        if (y < 0f) y = 0f; else if (y > size - 1.001f) y = size - 1.001f;
        int x0 = (int) x, y0 = (int) y;
        float fx = x - x0, fy = y - y0;
        int i00 = y0 * size + x0;
        float v00 = buf[i00], v10 = buf[i00 + 1];
        float v01 = buf[i00 + size], v11 = buf[i00 + size + 1];
        float top = v00 + (v10 - v00) * fx;
        float bot = v01 + (v11 - v01) * fx;
        return top + (bot - top) * fy;
    }

    private static void boxBlurRGBA(float[] r, float[] g, float[] b, float[] a, int size, int rad, int passes) {
        float[] tmp = new float[size * size];
        for (int p = 0; p < passes; p++) {
            boxBlurChannel(r, tmp, size, rad);
            boxBlurChannel(g, tmp, size, rad);
            boxBlurChannel(b, tmp, size, rad);
            boxBlurChannel(a, tmp, size, rad);
        }
    }

    private static float[] shiftAndBlurMask(float[] mask, int size, int dx, int dy, int rad, int passes) {
        float[] out = new float[size * size];
        for (int y = 0; y < size; y++) {
            int sy = y - dy;
            if (sy < 0 || sy >= size) continue;
            for (int x = 0; x < size; x++) {
                int sx = x - dx;
                if (sx < 0 || sx >= size) continue;
                out[y * size + x] = mask[sy * size + sx];
            }
        }
        float[] tmp = new float[size * size];
        for (int p = 0; p < passes; p++) boxBlurChannel(out, tmp, size, rad);
        return out;
    }

    private static void boxBlurChannel(float[] src, float[] tmp, int size, int rad) {
        float inv = 1f / (2 * rad + 1);
        // Horizontal pass
        for (int y = 0; y < size; y++) {
            int row = y * size;
            float sum = 0f;
            for (int i = -rad; i <= rad; i++) {
                int x = Math.max(0, Math.min(size - 1, i));
                sum += src[row + x];
            }
            for (int x = 0; x < size; x++) {
                tmp[row + x] = sum * inv;
                int xOut = Math.max(0, Math.min(size - 1, x - rad));
                int xIn = Math.max(0, Math.min(size - 1, x + rad + 1));
                sum += src[row + xIn] - src[row + xOut];
            }
        }
        // Vertical pass
        for (int x = 0; x < size; x++) {
            float sum = 0f;
            for (int i = -rad; i <= rad; i++) {
                int y = Math.max(0, Math.min(size - 1, i));
                sum += tmp[y * size + x];
            }
            for (int y = 0; y < size; y++) {
                src[y * size + x] = sum * inv;
                int yOut = Math.max(0, Math.min(size - 1, y - rad));
                int yIn = Math.max(0, Math.min(size - 1, y + rad + 1));
                sum += tmp[yIn * size + x] - tmp[yOut * size + x];
            }
        }
    }

    private static float hash21(int x, int y, long seed) {
        long h = x * 374761393L + y * 668265263L + seed * 1442695041L;
        h = (h ^ (h >> 13)) * 1274126177L;
        return ((h ^ (h >> 16)) & 0xFFFF) / 65535f;
    }

    private static float clamp01(float v) { return v < 0f ? 0f : (v > 1f ? 1f : v); }

    private static float smoothstep(float e0, float e1, float x) {
        float t = clamp01((x - e0) / (e1 - e0));
        return t * t * (3f - 2f * t);
    }

    private static float mod(float x, float y) {
        float r = x % y;
        return r < 0f ? r + y : r;
    }

    /** Draw centered crisp text overlay (used for Calendar icon etc.). */
    public static void drawCenteredText(Graphics2D g, String text, int cx, int cy, float fontSize, int argb, boolean bold) {
        Font font = new Font(Font.SANS_SERIF, bold ? Font.BOLD : Font.PLAIN, Math.round(fontSize));
        g.setFont(font);
        g.setColor(new Color(argb, true));
        java.awt.FontMetrics fm = g.getFontMetrics();
        int w = fm.stringWidth(text);
        int h = fm.getAscent() - fm.getDescent();
        g.drawString(text, cx - w / 2, cy + h / 2);
    }
}
