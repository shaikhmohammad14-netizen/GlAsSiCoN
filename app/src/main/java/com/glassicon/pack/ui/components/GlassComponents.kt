package com.glassicon.pack.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.data.IconBitmapCache
import com.glassicon.pack.model.PreviewShape
import com.glassicon.pack.model.ThemeMode
import com.glassicon.pack.ui.theme.LocalGlassPalette
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin

/** Soft studio / obsidian / ambient aurora gradient canvas backing every screen. */
@Composable
fun GlassBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val palette = LocalGlassPalette.current
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(palette.bgTop, palette.bgBottom),
                    start = Offset(0f, 0f),
                    end = Offset(1100f, 2200f)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (palette.mode) {
                ThemeMode.AMBIENT -> {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x90FFC8E6), Color.Transparent),
                            center = Offset(size.width * 0.16f, size.height * 0.14f),
                            radius = size.width * 0.78f
                        )
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x88B4E1FF), Color.Transparent),
                            center = Offset(size.width * 0.88f, size.height * 0.36f),
                            radius = size.width * 0.82f
                        )
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x70C9B8FF), Color.Transparent),
                            center = Offset(size.width * 0.45f, size.height * 0.84f),
                            radius = size.width * 0.85f
                        )
                    )
                }
                ThemeMode.DARK -> {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x286366F1), Color.Transparent),
                            center = Offset(size.width * 0.15f, size.height * 0.10f),
                            radius = size.width * 0.75f
                        )
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x22EC4899), Color.Transparent),
                            center = Offset(size.width * 0.85f, size.height * 0.78f),
                            radius = size.width * 0.70f
                        )
                    )
                }
                ThemeMode.LIGHT -> {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x45DCE6FF), Color.Transparent),
                            center = Offset(size.width * 0.82f, size.height * 0.10f),
                            radius = size.width * 0.72f
                        )
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x38FFE4F1), Color.Transparent),
                            center = Offset(size.width * 0.14f, size.height * 0.76f),
                            radius = size.width * 0.70f
                        )
                    )
                }
            }
        }
        content()
    }
}

/** Frosted translucent glass card matching the GlAsSiCoN visual language. */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 26.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val palette = LocalGlassPalette.current
    val shape = RoundedCornerShape(cornerRadius)
    Surface(
        modifier = modifier
            .shadow(
                elevation = if (palette.isDark) 6.dp else 12.dp,
                shape = shape,
                ambientColor = if (palette.isDark) Color.Black else Color(0x22586A9C),
                spotColor = if (palette.isDark) Color.Black else Color(0x1E586A9C)
            ),
        shape = shape,
        color = palette.cardFill,
        border = BorderStroke(1.dp, palette.cardBorder)
    ) {
        Box(content = content)
    }
}

/** Cached asynchronous icon renderer with optional display-only shape preview frame. */
@Composable
fun GlassIconImage(
    drawableName: String,
    contentDescription: String,
    size: Dp,
    modifier: Modifier = Modifier,
    previewShape: PreviewShape = PreviewShape.FREEFORM
) {
    val context = LocalContext.current
    val palette = LocalGlassPalette.current
    var bitmap by remember(drawableName) { mutableStateOf(IconBitmapCache.peek(drawableName)) }

    LaunchedEffect(drawableName) {
        if (bitmap == null) {
            bitmap = IconBitmapCache.load(context, drawableName)
        }
    }

    val containerModifier = when (previewShape) {
        PreviewShape.FREEFORM -> modifier.size(size)
        else -> {
            val shape = shapeForPreview(previewShape)
            modifier
                .size(size)
                .clip(shape)
                .background(if (palette.isDark) Color(0x38283148) else Color(0x98FFFFFF))
                .border(1.dp, if (palette.isDark) Color(0x40FFFFFF) else Color(0xCCFFFFFF), shape)
                .padding(size * 0.08f)
        }
    }

    Box(modifier = containerModifier, contentAlignment = Alignment.Center) {
        val bmp: ImageBitmap? = bitmap
        if (bmp != null) {
            Image(
                bitmap = bmp,
                contentDescription = contentDescription,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier
                    .size(size * 0.56f)
                    .clip(CircleShape)
                    .background(if (palette.isDark) Color(0x26FFFFFF) else Color(0x185A67F2))
            )
        }
    }
}

fun shapeForPreview(shape: PreviewShape): Shape = when (shape) {
    PreviewShape.FREEFORM -> RectangleShape
    PreviewShape.CIRCLE -> CircleShape
    PreviewShape.ROUNDED -> RoundedCornerShape(percent = 28)
    PreviewShape.SQUIRCLE -> GenericShape { size, _ ->
        val cx = size.width / 2f
        val cy = size.height / 2f
        val rx = cx * 0.96f
        val ry = cy * 0.96f
        val steps = 72
        val n = 4.2
        val path = Path()
        for (i in 0..steps) {
            val t = (i.toFloat() / steps) * (2.0 * Math.PI)
            val ct = cos(t)
            val st = sin(t)
            val x = cx + (if (ct >= 0) 1.0 else -1.0) * abs(ct).pow(2.0 / n) * rx
            val y = cy + (if (st >= 0) 1.0 else -1.0) * abs(st).pow(2.0 / n) * ry
            if (i == 0) path.moveTo(x.toFloat(), y.toFloat()) else path.lineTo(x.toFloat(), y.toFloat())
        }
        path.close()
        addPath(path)
    }
    PreviewShape.TEARDROP -> RoundedCornerShape(
        topStartPercent = 50,
        topEndPercent = 50,
        bottomEndPercent = 50,
        bottomStartPercent = 16
    )
}

/** Compact pill segmented switcher for Light / Dark / Ambient Gradient modes. */
@Composable
fun ThemeModeToggle(
    current: ThemeMode,
    onSelect: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalGlassPalette.current
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(if (palette.isDark) Color(0x3DFFFFFF) else Color(0x88FFFFFF))
            .border(1.dp, palette.cardBorder, RoundedCornerShape(50))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        ThemeMode.entries.forEach { mode ->
            val selected = mode == current
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (selected) palette.chipSelected else Color.Transparent)
                    .clickable { onSelect(mode) }
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = mode.label,
                    fontSize = 12.sp,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                    color = if (selected) palette.chipSelectedText else palette.textSecondary
                )
            }
        }
    }
}

@Composable
fun StatBadge(value: String, label: String, modifier: Modifier = Modifier) {
    val palette = LocalGlassPalette.current
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(if (palette.isDark) Color(0x28FFFFFF) else Color(0x6EFFFFFF))
            .border(1.dp, if (palette.isDark) Color(0x22FFFFFF) else Color(0xAAFFFFFF), RoundedCornerShape(18.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = palette.textPrimary)
        Spacer(Modifier.width(2.dp))
        Text(text = label, fontSize = 11.sp, color = palette.textSecondary)
    }
}
