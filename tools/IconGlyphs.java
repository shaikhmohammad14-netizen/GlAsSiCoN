import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

/**
 * Library of crisp organic SDF glyphs & brand-inspired minimal symbols
 * designed specifically for GlAsSiCoN frosted-glass front layers.
 */
public final class IconGlyphs {

    private IconGlyphs() {}

    // ---------- Helper transforms ----------
    public static GlassIconEngine.SDF shift(GlassIconEngine.SDF s, float dx, float dy) {
        return (x, y) -> s.eval(x - dx, y - dy);
    }

    public static GlassIconEngine.SDF scale(GlassIconEngine.SDF s, float sc) {
        return (x, y) -> s.eval(x / sc, y / sc) * sc;
    }

    public static GlassIconEngine.SDF rot(GlassIconEngine.SDF s, float deg) {
        float rad = (float) Math.toRadians(-deg);
        float c = (float) Math.cos(rad), sn = (float) Math.sin(rad);
        return (x, y) -> s.eval(x * c - y * sn, x * sn + y * c);
    }

    public static GlassIconEngine.SDF offset(GlassIconEngine.SDF s, float cx, float cy, float sc, float deg) {
        float rad = (float) Math.toRadians(-deg);
        float c = (float) Math.cos(rad), sn = (float) Math.sin(rad);
        return (x, y) -> {
            float dx = x - cx, dy = y - cy;
            return s.eval((dx * c - dy * sn) / sc, (dx * sn + dy * c) / sc) * sc;
        };
    }

    // ---------- Common Glyph SDFs (normalized roughly inside [-0.22..0.22]) ----------

    public static GlassIconEngine.SDF threeDots() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdCircle(x, y, -0.15f, 0f, 0.048f),
            Math.min(
                GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.048f),
                GlassIconEngine.sdCircle(x, y, 0.15f, 0f, 0.048f)));
    }

    public static GlassIconEngine.SDF docLines(int count) {
        return (x, y) -> {
            float m = Float.POSITIVE_INFINITY;
            float span = 0.28f;
            float start = -span * 0.5f;
            float step = count > 1 ? span / (count - 1) : 0f;
            for (int i = 0; i < count; i++) {
                float w = (i == count - 1) ? 0.13f : 0.20f;
                float lx = (i == count - 1) ? -0.07f : 0f;
                float d = GlassIconEngine.sdCapsule(x, y, lx - w, start + i * step, lx + w, start + i * step, 0.026f);
                if (d < m) m = d;
            }
            return m;
        };
    }

    public static GlassIconEngine.SDF plus() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdCapsule(x, y, -0.13f, 0f, 0.13f, 0f, 0.036f),
            GlassIconEngine.sdCapsule(x, y, 0f, -0.13f, 0f, 0.13f, 0.036f));
    }

    public static GlassIconEngine.SDF minus() {
        return (x, y) -> GlassIconEngine.sdCapsule(x, y, -0.13f, 0f, 0.13f, 0f, 0.038f);
    }

    public static GlassIconEngine.SDF cross() {
        return rot(plus(), 45f);
    }

    public static GlassIconEngine.SDF check() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdCapsule(x, y, -0.15f, 0.02f, -0.04f, 0.13f, 0.036f),
            GlassIconEngine.sdCapsule(x, y, -0.04f, 0.13f, 0.16f, -0.11f, 0.036f));
    }

    public static GlassIconEngine.SDF doubleCheck() {
        return (x, y) -> Math.min(shift(check(), -0.07f, 0f).eval(x, y),
            GlassIconEngine.sdCapsule(x, y, 0.02f, 0.12f, 0.22f, -0.11f, 0.032f));
    }

    public static GlassIconEngine.SDF play() {
        return (x, y) -> GlassIconEngine.sdTriangle(x, y, -0.10f, -0.16f, -0.10f, 0.16f, 0.16f, 0f, 0.042f);
    }

    public static GlassIconEngine.SDF pause() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdRoundBox(x, y, -0.085f, 0f, 0.045f, 0.15f, 0.032f),
            GlassIconEngine.sdRoundBox(x, y,  0.085f, 0f, 0.045f, 0.15f, 0.032f));
    }

    public static GlassIconEngine.SDF fastForward() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdTriangle(x, y, -0.18f, -0.12f, -0.18f, 0.12f, 0.01f, 0f, 0.028f),
            GlassIconEngine.sdTriangle(x, y, -0.01f, -0.12f, -0.01f, 0.12f, 0.18f, 0f, 0.028f));
    }

    public static GlassIconEngine.SDF musicNote() {
        return (x, y) -> {
            float stem = GlassIconEngine.sdCapsule(x, y, 0.05f, -0.17f, 0.05f, 0.12f, 0.032f);
            float head = GlassIconEngine.sdEllipseApprox(x, y, -0.03f, 0.14f, 0.095f, 0.072f);
            float flag = GlassIconEngine.sdCapsule(x, y, 0.05f, -0.17f, 0.18f, -0.09f, 0.032f);
            return GlassIconEngine.smin(Math.min(stem, flag), head, 0.025f);
        };
    }

    public static GlassIconEngine.SDF beamedNotes() {
        return (x, y) -> {
            float s1 = GlassIconEngine.sdCapsule(x, y, -0.10f, -0.14f, -0.10f, 0.12f, 0.026f);
            float s2 = GlassIconEngine.sdCapsule(x, y,  0.12f, -0.18f,  0.12f, 0.08f, 0.026f);
            float bar = GlassIconEngine.sdCapsule(x, y, -0.10f, -0.14f, 0.12f, -0.18f, 0.034f);
            float h1 = GlassIconEngine.sdEllipseApprox(x, y, -0.16f, 0.14f, 0.078f, 0.058f);
            float h2 = GlassIconEngine.sdEllipseApprox(x, y,  0.06f, 0.10f, 0.078f, 0.058f);
            return Math.min(Math.min(s1, s2), Math.min(bar, Math.min(h1, h2)));
        };
    }

    public static GlassIconEngine.SDF paperPlane() {
        return (x, y) -> {
            float body = GlassIconEngine.sdTriangle(x, y, -0.19f, 0.02f, 0.19f, -0.15f, 0.04f, 0.18f, 0.028f);
            float cut = GlassIconEngine.sdCapsule(x, y, -0.04f, 0.05f, 0.15f, -0.11f, 0.015f);
            return Math.max(body, -cut);
        };
    }

    public static GlassIconEngine.SDF phoneHandset() {
        return (x, y) -> {
            float arc = GlassIconEngine.sdArc(x, y, 0.07f, -0.05f, 0.22f, 0.048f, 118f, 222f);
            float e1 = GlassIconEngine.sdRotRoundBox(x, y, -0.09f, -0.15f, 0.058f, 0.040f, 0.024f, -38f);
            float e2 = GlassIconEngine.sdRotRoundBox(x, y,  0.08f,  0.14f, 0.058f, 0.040f, 0.024f, 52f);
            return GlassIconEngine.smin(arc, Math.min(e1, e2), 0.03f);
        };
    }

    public static GlassIconEngine.SDF mailV() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdCapsule(x, y, -0.24f, -0.11f, 0f, 0.09f, 0.024f),
            GlassIconEngine.sdCapsule(x, y,  0.24f, -0.11f, 0f, 0.09f, 0.024f));
    }

    public static GlassIconEngine.SDF cameraLens() {
        return (x, y) -> GlassIconEngine.sdRing(x, y, 0f, 0f, 0.14f, 0.044f);
    }

    public static GlassIconEngine.SDF lensDot() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdRing(x, y, 0f, 0f, 0.15f, 0.034f),
            GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.055f));
    }

    public static GlassIconEngine.SDF aperture() {
        return (x, y) -> {
            float r = GlassIconEngine.sdRing(x, y, 0f, 0f, 0.16f, 0.026f);
            float m = r;
            for (int i = 0; i < 6; i++) {
                double a = Math.toRadians(i * 60);
                float ax = (float) Math.cos(a) * 0.06f;
                float ay = (float) Math.sin(a) * 0.06f;
                float bx = (float) Math.cos(a + 0.85) * 0.17f;
                float by = (float) Math.sin(a + 0.85) * 0.17f;
                m = Math.min(m, GlassIconEngine.sdCapsule(x, y, ax, ay, bx, by, 0.016f));
            }
            return m;
        };
    }

    public static GlassIconEngine.SDF star() {
        return (x, y) -> GlassIconEngine.sdStar(x, y, 0f, 0f, 0.21f, 0.45f, 5, 0.026f);
    }

    public static GlassIconEngine.SDF sparkle() {
        return (x, y) -> GlassIconEngine.sdStar(x, y, 0f, 0f, 0.22f, 0.30f, 4, 0.020f);
    }

    public static GlassIconEngine.SDF sparklePair() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdStar(x, y, -0.05f, 0.03f, 0.18f, 0.28f, 4, 0.016f),
            GlassIconEngine.sdStar(x, y,  0.14f, -0.12f, 0.085f, 0.30f, 4, 0.010f));
    }

    public static GlassIconEngine.SDF heart() {
        return (x, y) -> GlassIconEngine.sdHeart(x, y, 0f, 0f, 0.28f, 0f);
    }

    public static GlassIconEngine.SDF bolt() {
        return (x, y) -> {
            float t1 = GlassIconEngine.sdTriangle(x, y, 0.06f, -0.22f, -0.13f, 0.02f, 0.05f, 0.02f, 0.022f);
            float t2 = GlassIconEngine.sdTriangle(x, y, -0.06f, 0.22f, 0.13f, -0.02f, -0.05f, -0.02f, 0.022f);
            return Math.min(t1, t2);
        };
    }

    public static GlassIconEngine.SDF wifi() {
        return (x, y) -> {
            float a1 = GlassIconEngine.sdArc(x, y, 0f, 0.16f, 0.30f, 0.028f, -135f, -45f);
            float a2 = GlassIconEngine.sdArc(x, y, 0f, 0.16f, 0.19f, 0.028f, -135f, -45f);
            float dot = GlassIconEngine.sdCircle(x, y, 0f, 0.12f, 0.044f);
            return Math.min(dot, Math.min(a1, a2));
        };
    }

    public static GlassIconEngine.SDF soundWaves() {
        return (x, y) -> {
            float b1 = GlassIconEngine.sdCapsule(x, y, -0.15f, -0.06f, -0.15f, 0.06f, 0.028f);
            float b2 = GlassIconEngine.sdCapsule(x, y, -0.05f, -0.14f, -0.05f, 0.14f, 0.028f);
            float b3 = GlassIconEngine.sdCapsule(x, y,  0.05f, -0.18f,  0.05f, 0.18f, 0.028f);
            float b4 = GlassIconEngine.sdCapsule(x, y,  0.15f, -0.09f,  0.15f, 0.09f, 0.028f);
            return Math.min(Math.min(b1, b2), Math.min(b3, b4));
        };
    }

    public static GlassIconEngine.SDF spotifyWaves() {
        return (x, y) -> {
            float a1 = GlassIconEngine.sdArc(x, y, 0f, 0.24f, 0.34f, 0.028f, -125f, -55f);
            float a2 = GlassIconEngine.sdArc(x, y, 0f, 0.24f, 0.24f, 0.026f, -125f, -55f);
            float a3 = GlassIconEngine.sdArc(x, y, 0f, 0.24f, 0.14f, 0.023f, -125f, -55f);
            return Math.min(a1, Math.min(a2, a3));
        };
    }

    public static GlassIconEngine.SDF bluetooth() {
        return (x, y) -> {
            float s = GlassIconEngine.sdCapsule(x, y, 0f, -0.19f, 0f, 0.19f, 0.026f);
            float u1 = GlassIconEngine.sdCapsule(x, y, 0f, -0.19f, 0.12f, -0.09f, 0.025f);
            float u2 = GlassIconEngine.sdCapsule(x, y, 0.12f, -0.09f, -0.11f, 0.09f, 0.025f);
            float l1 = GlassIconEngine.sdCapsule(x, y, 0f, 0.19f, 0.12f, 0.09f, 0.025f);
            float l2 = GlassIconEngine.sdCapsule(x, y, 0.12f, 0.09f, -0.11f, -0.09f, 0.025f);
            return Math.min(s, Math.min(Math.min(u1, u2), Math.min(l1, l2)));
        };
    }

    public static GlassIconEngine.SDF clockHands(float hDeg, float mDeg) {
        return (x, y) -> {
            float hr = (float) Math.toRadians(hDeg);
            float mr = (float) Math.toRadians(mDeg);
            float h = GlassIconEngine.sdCapsule(x, y, 0f, 0f, (float) Math.cos(hr) * 0.14f, (float) Math.sin(hr) * 0.14f, 0.032f);
            float m = GlassIconEngine.sdCapsule(x, y, 0f, 0f, (float) Math.cos(mr) * 0.21f, (float) Math.sin(mr) * 0.21f, 0.026f);
            float dot = GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.044f);
            return Math.min(dot, Math.min(h, m));
        };
    }

    public static GlassIconEngine.SDF sliders() {
        return (x, y) -> {
            float l1 = GlassIconEngine.sdCapsule(x, y, -0.18f, -0.10f, 0.18f, -0.10f, 0.022f);
            float c1 = GlassIconEngine.sdCircle(x, y, -0.06f, -0.10f, 0.056f);
            float l2 = GlassIconEngine.sdCapsule(x, y, -0.18f, 0.09f, 0.18f, 0.09f, 0.022f);
            float c2 = GlassIconEngine.sdCircle(x, y,  0.08f, 0.09f, 0.056f);
            return Math.min(Math.min(l1, c1), Math.min(l2, c2));
        };
    }

    public static GlassIconEngine.SDF bars() {
        return (x, y) -> {
            float b1 = GlassIconEngine.sdRoundBox(x, y, -0.14f, 0.07f, 0.044f, 0.09f, 0.028f);
            float b2 = GlassIconEngine.sdRoundBox(x, y,  0.00f, 0.00f, 0.044f, 0.16f, 0.028f);
            float b3 = GlassIconEngine.sdRoundBox(x, y,  0.14f, 0.03f, 0.044f, 0.13f, 0.028f);
            return Math.min(b1, Math.min(b2, b3));
        };
    }

    public static GlassIconEngine.SDF trendUp() {
        return (x, y) -> {
            float l1 = GlassIconEngine.sdCapsule(x, y, -0.18f, 0.10f, -0.04f, -0.03f, 0.028f);
            float l2 = GlassIconEngine.sdCapsule(x, y, -0.04f, -0.03f, 0.05f, 0.04f, 0.028f);
            float l3 = GlassIconEngine.sdCapsule(x, y,  0.05f, 0.04f, 0.18f, -0.10f, 0.028f);
            float ah1 = GlassIconEngine.sdCapsule(x, y, 0.18f, -0.10f, 0.08f, -0.10f, 0.026f);
            float ah2 = GlassIconEngine.sdCapsule(x, y, 0.18f, -0.10f, 0.18f, 0.0f, 0.026f);
            return Math.min(Math.min(l1, l2), Math.min(l3, Math.min(ah1, ah2)));
        };
    }

    public static GlassIconEngine.SDF downloadArrow() {
        return (x, y) -> {
            float s = GlassIconEngine.sdCapsule(x, y, 0f, -0.15f, 0f, 0.06f, 0.030f);
            float l = GlassIconEngine.sdCapsule(x, y, -0.11f, -0.03f, 0f, 0.08f, 0.030f);
            float r = GlassIconEngine.sdCapsule(x, y,  0.11f, -0.03f, 0f, 0.08f, 0.030f);
            float b = GlassIconEngine.sdCapsule(x, y, -0.15f, 0.16f, 0.15f, 0.16f, 0.026f);
            return Math.min(Math.min(s, b), Math.min(l, r));
        };
    }

    public static GlassIconEngine.SDF uploadArrow() {
        return (x, y) -> {
            float s = GlassIconEngine.sdCapsule(x, y, 0f, 0.08f, 0f, -0.14f, 0.030f);
            float l = GlassIconEngine.sdCapsule(x, y, -0.11f, -0.03f, 0f, -0.14f, 0.030f);
            float r = GlassIconEngine.sdCapsule(x, y,  0.11f, -0.03f, 0f, -0.14f, 0.030f);
            float b = GlassIconEngine.sdCapsule(x, y, -0.15f, 0.16f, 0.15f, 0.16f, 0.026f);
            return Math.min(Math.min(s, b), Math.min(l, r));
        };
    }

    public static GlassIconEngine.SDF swapArrows() {
        return (x, y) -> {
            float top = GlassIconEngine.sdCapsule(x, y, -0.15f, -0.07f, 0.14f, -0.07f, 0.024f);
            float ta = GlassIconEngine.sdCapsule(x, y, 0.14f, -0.07f, 0.06f, -0.15f, 0.024f);
            float bot = GlassIconEngine.sdCapsule(x, y, 0.15f, 0.07f, -0.14f, 0.07f, 0.024f);
            float ba = GlassIconEngine.sdCapsule(x, y, -0.14f, 0.07f, -0.06f, 0.15f, 0.024f);
            return Math.min(Math.min(top, ta), Math.min(bot, ba));
        };
    }

    public static GlassIconEngine.SDF keyhole() {
        return (x, y) -> {
            float head = GlassIconEngine.sdCircle(x, y, 0f, -0.04f, 0.068f);
            float stem = GlassIconEngine.sdCapsule(x, y, 0f, 0.0f, 0f, 0.12f, 0.036f);
            return GlassIconEngine.smin(head, stem, 0.02f);
        };
    }

    public static GlassIconEngine.SDF eye() {
        return (x, y) -> {
            float a1 = GlassIconEngine.sdArc(x, y, 0f, 0.14f, 0.25f, 0.024f, -138f, -42f);
            float a2 = GlassIconEngine.sdArc(x, y, 0f, -0.14f, 0.25f, 0.024f, 42f, 138f);
            float pupil = GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.068f);
            return Math.min(pupil, Math.min(a1, a2));
        };
    }

    public static GlassIconEngine.SDF gridDots() {
        return (x, y) -> {
            float d1 = GlassIconEngine.sdRoundBox(x, y, -0.095f, -0.095f, 0.060f, 0.060f, 0.028f);
            float d2 = GlassIconEngine.sdRoundBox(x, y,  0.095f, -0.095f, 0.060f, 0.060f, 0.028f);
            float d3 = GlassIconEngine.sdRoundBox(x, y, -0.095f,  0.095f, 0.060f, 0.060f, 0.028f);
            float d4 = GlassIconEngine.sdRoundBox(x, y,  0.095f,  0.095f, 0.060f, 0.060f, 0.028f);
            return Math.min(Math.min(d1, d2), Math.min(d3, d4));
        };
    }

    public static GlassIconEngine.SDF codeBrackets() {
        return (x, y) -> {
            float l1 = GlassIconEngine.sdCapsule(x, y, -0.08f, -0.11f, -0.19f, 0f, 0.028f);
            float l2 = GlassIconEngine.sdCapsule(x, y, -0.19f, 0f, -0.08f, 0.11f, 0.028f);
            float r1 = GlassIconEngine.sdCapsule(x, y,  0.08f, -0.11f,  0.19f, 0f, 0.028f);
            float r2 = GlassIconEngine.sdCapsule(x, y,  0.19f, 0f,  0.08f, 0.11f, 0.028f);
            return Math.min(Math.min(l1, l2), Math.min(r1, r2));
        };
    }

    public static GlassIconEngine.SDF terminalPrompt() {
        return (x, y) -> {
            float a1 = GlassIconEngine.sdCapsule(x, y, -0.16f, -0.10f, -0.03f, 0f, 0.028f);
            float a2 = GlassIconEngine.sdCapsule(x, y, -0.03f, 0f, -0.16f, 0.10f, 0.028f);
            float u  = GlassIconEngine.sdCapsule(x, y, 0.02f, 0.11f, 0.17f, 0.11f, 0.028f);
            return Math.min(u, Math.min(a1, a2));
        };
    }

    public static GlassIconEngine.SDF gitBranch() {
        return (x, y) -> {
            float c1 = GlassIconEngine.sdCircle(x, y, -0.10f, -0.11f, 0.052f);
            float c2 = GlassIconEngine.sdCircle(x, y, -0.10f,  0.12f, 0.052f);
            float c3 = GlassIconEngine.sdCircle(x, y,  0.11f, -0.04f, 0.052f);
            float s = GlassIconEngine.sdCapsule(x, y, -0.10f, -0.06f, -0.10f, 0.07f, 0.024f);
            float b = GlassIconEngine.sdCapsule(x, y, -0.07f, 0.09f, 0.09f, -0.01f, 0.024f);
            return Math.min(Math.min(c1, c2), Math.min(c3, Math.min(s, b)));
        };
    }

    public static GlassIconEngine.SDF magnifier() {
        return (x, y) -> {
            float r = GlassIconEngine.sdRing(x, y, -0.04f, -0.04f, 0.12f, 0.032f);
            float h = GlassIconEngine.sdCapsule(x, y, 0.05f, 0.05f, 0.16f, 0.16f, 0.034f);
            return Math.min(r, h);
        };
    }

    public static GlassIconEngine.SDF globeGrid() {
        return (x, y) -> {
            float outer = GlassIconEngine.sdRing(x, y, 0f, 0f, 0.18f, 0.022f);
            float eq = GlassIconEngine.sdCapsule(x, y, -0.17f, 0f, 0.17f, 0f, 0.018f);
            float mer = GlassIconEngine.sdCapsule(x, y, 0f, -0.17f, 0f, 0.17f, 0.018f);
            float rx = Math.abs(x) / 0.09f, ry = y / 0.18f;
            float ov = Math.abs((float) Math.sqrt(rx * rx + ry * ry) - 1f) * 0.085f - 0.014f;
            return Math.min(Math.min(outer, ov), Math.min(eq, mer));
        };
    }

    public static GlassIconEngine.SDF compassNeedle() {
        return (x, y) -> {
            float t1 = GlassIconEngine.sdTriangle(x, y, -0.07f, 0.0f, 0.07f, 0.0f, 0.10f, -0.18f, 0.018f);
            float t2 = GlassIconEngine.sdTriangle(x, y, -0.07f, 0.0f, 0.07f, 0.0f, -0.10f, 0.18f, 0.018f);
            return Math.min(t1, t2);
        };
    }

    public static GlassIconEngine.SDF micCapsule() {
        return (x, y) -> {
            float cap = GlassIconEngine.sdRoundBox(x, y, 0f, -0.04f, 0.075f, 0.12f, 0.070f);
            float arc = GlassIconEngine.sdArc(x, y, 0f, -0.01f, 0.135f, 0.022f, 0f, 180f);
            float stem = GlassIconEngine.sdCapsule(x, y, 0f, 0.12f, 0f, 0.19f, 0.022f);
            float base = GlassIconEngine.sdCapsule(x, y, -0.08f, 0.19f, 0.08f, 0.19f, 0.022f);
            return Math.min(Math.min(cap, arc), Math.min(stem, base));
        };
    }

    public static GlassIconEngine.SDF dpad() {
        return (x, y) -> {
            float h = GlassIconEngine.sdRoundBox(x, y, 0f, 0f, 0.14f, 0.048f, 0.024f);
            float v = GlassIconEngine.sdRoundBox(x, y, 0f, 0f, 0.048f, 0.14f, 0.024f);
            return Math.min(h, v);
        };
    }

    public static GlassIconEngine.SDF gameButtons() {
        return (x, y) -> {
            float d = GlassIconEngine.sdCapsule(x, y, -0.16f, 0f, -0.05f, 0f, 0.026f);
            float v = GlassIconEngine.sdCapsule(x, y, -0.105f, -0.055f, -0.105f, 0.055f, 0.026f);
            float b1 = GlassIconEngine.sdCircle(x, y, 0.10f, -0.055f, 0.036f);
            float b2 = GlassIconEngine.sdCircle(x, y, 0.15f, 0.015f, 0.036f);
            float b3 = GlassIconEngine.sdCircle(x, y, 0.07f, 0.055f, 0.036f);
            return Math.min(Math.min(d, v), Math.min(b1, Math.min(b2, b3)));
        };
    }

    public static GlassIconEngine.SDF shoppingHandle() {
        return (x, y) -> GlassIconEngine.sdArc(x, y, 0f, -0.02f, 0.12f, 0.030f, -180f, 0f);
    }

    public static GlassIconEngine.SDF cart() {
        return (x, y) -> {
            float top = GlassIconEngine.sdCapsule(x, y, -0.16f, -0.08f, 0.17f, -0.08f, 0.022f);
            float bot = GlassIconEngine.sdCapsule(x, y, -0.11f,  0.07f, 0.12f,  0.07f, 0.022f);
            float l = GlassIconEngine.sdCapsule(x, y, -0.16f, -0.08f, -0.11f, 0.07f, 0.022f);
            float r = GlassIconEngine.sdCapsule(x, y,  0.17f, -0.08f,  0.12f, 0.07f, 0.022f);
            float w1 = GlassIconEngine.sdCircle(x, y, -0.08f, 0.16f, 0.038f);
            float w2 = GlassIconEngine.sdCircle(x, y,  0.09f, 0.16f, 0.038f);
            return Math.min(Math.min(Math.min(top, bot), Math.min(l, r)), Math.min(w1, w2));
        };
    }

    public static GlassIconEngine.SDF tagPercent() {
        return (x, y) -> {
            float slash = GlassIconEngine.sdCapsule(x, y, -0.12f, 0.12f, 0.12f, -0.12f, 0.028f);
            float c1 = GlassIconEngine.sdRing(x, y, -0.09f, -0.09f, 0.052f, 0.024f);
            float c2 = GlassIconEngine.sdRing(x, y,  0.09f,  0.09f, 0.052f, 0.024f);
            return Math.min(slash, Math.min(c1, c2));
        };
    }

    public static GlassIconEngine.SDF crown() {
        return (x, y) -> {
            float b = GlassIconEngine.sdCapsule(x, y, -0.17f, 0.11f, 0.17f, 0.11f, 0.032f);
            float t1 = GlassIconEngine.sdTriangle(x, y, -0.17f, 0.10f, -0.03f, 0.10f, -0.18f, -0.11f, 0.022f);
            float t2 = GlassIconEngine.sdTriangle(x, y, -0.09f, 0.10f,  0.09f, 0.10f,  0.00f, -0.15f, 0.024f);
            float t3 = GlassIconEngine.sdTriangle(x, y,  0.03f, 0.10f,  0.17f, 0.10f,  0.18f, -0.11f, 0.022f);
            return Math.min(Math.min(b, t1), Math.min(t2, t3));
        };
    }

    public static GlassIconEngine.SDF calcGrid() {
        return (x, y) -> {
            float p = GlassIconEngine.sdCapsule(x, y, -0.15f, -0.09f, -0.04f, -0.09f, 0.022f);
            float pv = GlassIconEngine.sdCapsule(x, y, -0.095f, -0.145f, -0.095f, -0.035f, 0.022f);
            float m = GlassIconEngine.sdCapsule(x, y, 0.04f, -0.09f, 0.15f, -0.09f, 0.022f);
            float x1 = GlassIconEngine.sdCapsule(x, y, -0.135f, 0.05f, -0.055f, 0.13f, 0.022f);
            float x2 = GlassIconEngine.sdCapsule(x, y, -0.055f, 0.05f, -0.135f, 0.13f, 0.022f);
            float eq1 = GlassIconEngine.sdCapsule(x, y, 0.04f, 0.065f, 0.15f, 0.065f, 0.022f);
            float eq2 = GlassIconEngine.sdCapsule(x, y, 0.04f, 0.125f, 0.15f, 0.125f, 0.022f);
            return Math.min(Math.min(Math.min(p, pv), m), Math.min(Math.min(x1, x2), Math.min(eq1, eq2)));
        };
    }

    public static GlassIconEngine.SDF batteryBar() {
        return (x, y) -> {
            float b1 = GlassIconEngine.sdRoundBox(x, y, -0.11f, 0f, 0.042f, 0.09f, 0.022f);
            float b2 = GlassIconEngine.sdRoundBox(x, y,  0.00f, 0f, 0.042f, 0.09f, 0.022f);
            float b3 = GlassIconEngine.sdRoundBox(x, y,  0.11f, 0f, 0.042f, 0.09f, 0.022f);
            return Math.min(b1, Math.min(b2, b3));
        };
    }

    public static GlassIconEngine.SDF qrCorner() {
        return (x, y) -> {
            float tl = GlassIconEngine.sdRing(x, y, -0.10f, -0.10f, 0.06f, 0.022f);
            float tr = GlassIconEngine.sdRing(x, y,  0.10f, -0.10f, 0.06f, 0.022f);
            float bl = GlassIconEngine.sdRing(x, y, -0.10f,  0.10f, 0.06f, 0.022f);
            float br = GlassIconEngine.sdRoundBox(x, y, 0.10f, 0.10f, 0.05f, 0.05f, 0.020f);
            return Math.min(Math.min(tl, tr), Math.min(bl, br));
        };
    }

    public static GlassIconEngine.SDF fingerArc() {
        return (x, y) -> {
            float a1 = GlassIconEngine.sdArc(x, y, 0f, 0.04f, 0.17f, 0.020f, -155f, -25f);
            float a2 = GlassIconEngine.sdArc(x, y, 0f, 0.04f, 0.11f, 0.020f, -165f, 15f);
            float a3 = GlassIconEngine.sdArc(x, y, 0f, 0.04f, 0.05f, 0.020f, -150f, 110f);
            return Math.min(a1, Math.min(a2, a3));
        };
    }

    public static GlassIconEngine.SDF crescent() {
        return (x, y) -> {
            float outer = GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.17f);
            float cut = GlassIconEngine.sdCircle(x, y, 0.08f, -0.06f, 0.15f);
            return Math.max(outer, -cut);
        };
    }

    public static GlassIconEngine.SDF sunGlyph() {
        return (x, y) -> {
            float c = GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.10f);
            float m = c;
            for (int i = 0; i < 8; i++) {
                double a = i * Math.PI * 0.25;
                float rx = (float) Math.cos(a), ry = (float) Math.sin(a);
                m = Math.min(m, GlassIconEngine.sdCapsule(x, y, rx * 0.15f, ry * 0.15f, rx * 0.20f, ry * 0.20f, 0.022f));
            }
            return m;
        };
    }

    public static GlassIconEngine.SDF planeGlyph() {
        return (x, y) -> {
            float f = GlassIconEngine.sdCapsule(x, y, -0.17f, 0.17f, 0.17f, -0.17f, 0.030f);
            float w = GlassIconEngine.sdCapsule(x, y, -0.14f, -0.06f, 0.14f, 0.14f, 0.026f);
            float t = GlassIconEngine.sdCapsule(x, y, -0.18f, 0.06f, -0.06f, 0.18f, 0.024f);
            return Math.min(f, Math.min(w, t));
        };
    }

    public static GlassIconEngine.SDF pinDot() {
        return (x, y) -> GlassIconEngine.sdCircle(x, y, 0f, -0.02f, 0.095f);
    }

    public static GlassIconEngine.SDF linkChain() {
        return (x, y) -> {
            float a = GlassIconEngine.sdRotRoundBox(x, y, -0.06f, 0.05f, 0.11f, 0.065f, 0.060f, -45f);
            float ai = GlassIconEngine.sdRotRoundBox(x, y, -0.06f, 0.05f, 0.075f, 0.032f, 0.028f, -45f);
            float b = GlassIconEngine.sdRotRoundBox(x, y, 0.06f, -0.05f, 0.11f, 0.065f, 0.060f, -45f);
            float bi = GlassIconEngine.sdRotRoundBox(x, y, 0.06f, -0.05f, 0.075f, 0.032f, 0.028f, -45f);
            return Math.min(Math.max(a, -ai), Math.max(b, -bi));
        };
    }

    public static GlassIconEngine.SDF infinity() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdRing(x, y, -0.10f, 0f, 0.085f, 0.026f),
            GlassIconEngine.sdRing(x, y,  0.10f, 0f, 0.085f, 0.026f));
    }

    public static GlassIconEngine.SDF homeRoof() {
        return (x, y) -> {
            float r1 = GlassIconEngine.sdCapsule(x, y, -0.17f, 0.0f, 0f, -0.15f, 0.030f);
            float r2 = GlassIconEngine.sdCapsule(x, y,  0.17f, 0.0f, 0f, -0.15f, 0.030f);
            float body = GlassIconEngine.sdRoundBox(x, y, 0f, 0.08f, 0.11f, 0.085f, 0.022f);
            return Math.min(body, Math.min(r1, r2));
        };
    }

    public static GlassIconEngine.SDF bell() {
        return (x, y) -> {
            float dome = GlassIconEngine.sdRoundBox(x, y, 0f, -0.01f, 0.12f, 0.13f, 0.11f);
            float brim = GlassIconEngine.sdCapsule(x, y, -0.16f, 0.09f, 0.16f, 0.09f, 0.032f);
            float clap = GlassIconEngine.sdCircle(x, y, 0f, 0.17f, 0.042f);
            return Math.min(clap, GlassIconEngine.smin(dome, brim, 0.03f));
        };
    }

    public static GlassIconEngine.SDF leaf() {
        return (x, y) -> {
            float a = GlassIconEngine.sdRotRoundBox(x, y, 0f, 0f, 0.16f, 0.10f, 0.095f, -38f);
            float vein = GlassIconEngine.sdCapsule(x, y, -0.12f, 0.12f, 0.10f, -0.10f, 0.018f);
            return Math.max(a, -vein);
        };
    }

    public static GlassIconEngine.SDF crossHealth() {
        return (x, y) -> Math.min(
            GlassIconEngine.sdRoundBox(x, y, 0f, 0f, 0.15f, 0.055f, 0.028f),
            GlassIconEngine.sdRoundBox(x, y, 0f, 0f, 0.055f, 0.15f, 0.028f));
    }

    public static GlassIconEngine.SDF speaker() {
        return (x, y) -> {
            float box = GlassIconEngine.sdRoundBox(x, y, -0.11f, 0f, 0.055f, 0.068f, 0.020f);
            float cone = GlassIconEngine.sdTriangle(x, y, -0.10f, 0f, 0.04f, -0.14f, 0.04f, 0.14f, 0.020f);
            float w = GlassIconEngine.sdArc(x, y, 0.05f, 0f, 0.11f, 0.022f, -48f, 48f);
            return Math.min(w, GlassIconEngine.smin(box, cone, 0.02f));
        };
    }

    public static GlassIconEngine.SDF currency(String symbol) {
        // Rendered via crisp supersampled sans-serif text overlay in front glass center
        throw new UnsupportedOperationException("Use textOverlayGlyph");
    }

    public static GlassIconEngine.TextOverlay textGlyph(String txt, float xFrac, float yFrac, float sizeFrac, int argb) {
        return (g, s) -> GlassIconEngine.drawCenteredText(
            g, txt, Math.round(s * xFrac), Math.round(s * yFrac), s * sizeFrac, argb, true);
    }

    public static GlassIconEngine.TextOverlay shadowTextGlyph(String txt, float xFrac, float yFrac, float sizeFrac, int argb) {
        return (g, s) -> {
            int cx = Math.round(s * xFrac), cy = Math.round(s * yFrac);
            float fs = s * sizeFrac;
            GlassIconEngine.drawCenteredText(g, txt, cx, cy + Math.round(s * 0.012f), fs, 0x2E1A2238, true);
            GlassIconEngine.drawCenteredText(g, txt, cx, cy, fs, argb, true);
        };
    }

    public static GlassIconEngine.SDF walletCardLine() {
        return (x, y) -> GlassIconEngine.sdRoundBox(x, y, -0.12f, 0.12f, 0.13f, 0.026f, 0.013f);
    }

    public static GlassIconEngine.SDF pieSlice() {
        return (x, y) -> {
            float c = GlassIconEngine.sdCircle(x, y, 0f, 0f, 0.18f);
            float l1 = GlassIconEngine.sdCapsule(x, y, 0f, 0f, 0f, -0.18f, 0.022f);
            float l2 = GlassIconEngine.sdCapsule(x, y, 0f, 0f, 0.17f, 0.06f, 0.022f);
            return Math.min(GlassIconEngine.sdRing(x, y, 0f, 0f, 0.16f, 0.024f), Math.min(l1, l2));
        };
    }

    public static GlassIconEngine.SDF checklist() {
        return (x, y) -> {
            float c = GlassIconEngine.sdCapsule(x, y, -0.16f, -0.07f, -0.11f, -0.02f, 0.022f);
            float c2 = GlassIconEngine.sdCapsule(x, y, -0.11f, -0.02f, -0.04f, -0.12f, 0.022f);
            float l1 = GlassIconEngine.sdCapsule(x, y, 0.02f, -0.07f, 0.17f, -0.07f, 0.024f);
            float d2 = GlassIconEngine.sdCircle(x, y, -0.10f, 0.09f, 0.032f);
            float l2 = GlassIconEngine.sdCapsule(x, y, 0.02f, 0.09f, 0.17f, 0.09f, 0.024f);
            return Math.min(Math.min(Math.min(c, c2), l1), Math.min(d2, l2));
        };
    }

    public static GlassIconEngine.SDF layers() {
        return (x, y) -> {
            float r1 = GlassIconEngine.sdCapsule(x, y, -0.16f, -0.02f, 0f, -0.12f, 0.026f);
            float r2 = GlassIconEngine.sdCapsule(x, y, 0f, -0.12f, 0.16f, -0.02f, 0.026f);
            float r3 = GlassIconEngine.sdCapsule(x, y, 0.16f, -0.02f, 0f, 0.08f, 0.026f);
            float r4 = GlassIconEngine.sdCapsule(x, y, 0f, 0.08f, -0.16f, -0.02f, 0.026f);
            float b1 = GlassIconEngine.sdCapsule(x, y, -0.15f, 0.07f, 0f, 0.17f, 0.024f);
            float b2 = GlassIconEngine.sdCapsule(x, y, 0f, 0.17f, 0.15f, 0.07f, 0.024f);
            return Math.min(Math.min(Math.min(r1, r2), Math.min(r3, r4)), Math.min(b1, b2));
        };
    }

    public static GlassIconEngine.SDF ringDot() {
        return (x, y) -> GlassIconEngine.sdRing(x, y, 0f, 0f, 0.13f, 0.040f);
    }

    public static GlassIconEngine.SDF hash() {
        return (x, y) -> {
            float v1 = GlassIconEngine.sdCapsule(x, y, -0.06f, -0.15f, -0.09f, 0.15f, 0.026f);
            float v2 = GlassIconEngine.sdCapsule(x, y,  0.09f, -0.15f,  0.06f, 0.15f, 0.026f);
            float h1 = GlassIconEngine.sdCapsule(x, y, -0.15f, -0.06f, 0.15f, -0.06f, 0.026f);
            float h2 = GlassIconEngine.sdCapsule(x, y, -0.15f,  0.06f, 0.15f,  0.06f, 0.026f);
            return Math.min(Math.min(v1, v2), Math.min(h1, h2));
        };
    }

    public static GlassIconEngine.SDF diamond() {
        return (x, y) -> GlassIconEngine.sdPolygon(x, y, 0f, 0f, 0.17f, 4, 0f, 0.032f);
    }

    public static GlassIconEngine.SDF snowflake() {
        return (x, y) -> {
            float a = GlassIconEngine.sdCapsule(x, y, 0f, -0.18f, 0f, 0.18f, 0.022f);
            float b = GlassIconEngine.sdCapsule(x, y, -0.15f, -0.09f, 0.15f, 0.09f, 0.022f);
            float c = GlassIconEngine.sdCapsule(x, y, -0.15f,  0.09f, 0.15f, -0.09f, 0.022f);
            return Math.min(a, Math.min(b, c));
        };
    }

    public static GlassIconEngine.SDF trainFront() {
        return (x, y) -> {
            float win = GlassIconEngine.sdRoundBox(x, y, 0f, -0.05f, 0.13f, 0.08f, 0.03f);
            float l1 = GlassIconEngine.sdCircle(x, y, -0.08f, 0.12f, 0.034f);
            float l2 = GlassIconEngine.sdCircle(x, y,  0.08f, 0.12f, 0.034f);
            return Math.min(win, Math.min(l1, l2));
        };
    }

    public static GlassIconEngine.SDF filmStrip() {
        return (x, y) -> {
            float p = play().eval(x, y);
            float d1 = GlassIconEngine.sdCircle(x, y, -0.19f, -0.10f, 0.025f);
            float d2 = GlassIconEngine.sdCircle(x, y, -0.19f,  0.10f, 0.025f);
            float d3 = GlassIconEngine.sdCircle(x, y,  0.19f, -0.10f, 0.025f);
            float d4 = GlassIconEngine.sdCircle(x, y,  0.19f,  0.10f, 0.025f);
            return Math.min(p, Math.min(Math.min(d1, d2), Math.min(d3, d4)));
        };
    }
}
