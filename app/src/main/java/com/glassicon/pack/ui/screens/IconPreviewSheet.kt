package com.glassicon.pack.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glassicon.pack.model.IconEntry
import com.glassicon.pack.model.PreviewShape
import com.glassicon.pack.model.ThemeMode
import com.glassicon.pack.ui.components.GlassIconImage
import com.glassicon.pack.ui.components.ThemeModeToggle
import com.glassicon.pack.ui.theme.LocalGlassPalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconPreviewSheet(
    entry: IconEntry,
    isFavorite: Boolean,
    initialMode: ThemeMode,
    initialShape: PreviewShape,
    onToggleFavorite: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val palette = LocalGlassPalette.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var stageMode by remember { mutableStateOf(initialMode) }
    var stageShape by remember { mutableStateOf(initialShape) }
    var iconSizeDp by remember { mutableFloatStateOf(108f) }

    val stageBrush = when (stageMode) {
        ThemeMode.LIGHT -> Brush.linearGradient(listOf(Color(0xFFF6F7FC), Color(0xFFE7ECF8)))
        ThemeMode.DARK -> Brush.linearGradient(listOf(Color(0xFF0E1016), Color(0xFF181C28)))
        ThemeMode.AMBIENT -> Brush.linearGradient(listOf(Color(0xFFEBDCFF), Color(0xFFD6EEFF), Color(0xFFFFE1EF)))
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = if (palette.isDark) Color(0xFF161A26) else Color(0xFFF8F9FE)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.label,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = palette.textPrimary
                    )
                    Text(
                        text = "${entry.category} • ${entry.drawable}",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace,
                        color = palette.textSecondary
                    )
                }
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Toggle favorite",
                        tint = if (isFavorite) Color(0xFFEC4899) else palette.textSecondary
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            // Interactive preview stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(192.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(stageBrush)
                    .border(1.dp, palette.cardBorder, RoundedCornerShape(26.dp)),
                contentAlignment = Alignment.Center
            ) {
                GlassIconImage(
                    drawableName = entry.drawable,
                    contentDescription = entry.label,
                    size = iconSizeDp.dp,
                    previewShape = stageShape
                )
            }

            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Backdrop", fontSize = 12.sp, color = palette.textSecondary)
                ThemeModeToggle(current = stageMode, onSelect = { stageMode = it })
            }

            Spacer(Modifier.height(10.dp))
            Text("Shape Preview", fontSize = 12.sp, color = palette.textSecondary)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PreviewShape.entries.forEach { shape ->
                    FilterChip(
                        selected = stageShape == shape,
                        onClick = { stageShape = shape },
                        label = { Text(shape.label, fontSize = 12.sp) }
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Size", fontSize = 12.sp, color = palette.textSecondary)
                Spacer(Modifier.width(12.dp))
                Slider(
                    value = iconSizeDp,
                    onValueChange = { iconSizeDp = it },
                    valueRange = 48f..136f,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Text("${iconSizeDp.toInt()} dp", fontSize = 12.sp, color = palette.textPrimary)
            }

            Spacer(Modifier.height(12.dp))
            Text(
                text = "Component Mappings (${entry.components.size})",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.textPrimary
            )
            Spacer(Modifier.height(6.dp))
            entry.components.forEach { comp ->
                val full = "ComponentInfo{$comp}"
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (palette.isDark) Color(0x28FFFFFF) else Color(0x88E9EEF9))
                        .padding(start = 12.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = comp,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = palette.textPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = { copyToClipboard(context, entry.label, full) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = "Copy mapping",
                            tint = palette.accent,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun copyToClipboard(context: Context, label: String, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cm.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(context, "Copied component mapping", Toast.LENGTH_SHORT).show()
}
