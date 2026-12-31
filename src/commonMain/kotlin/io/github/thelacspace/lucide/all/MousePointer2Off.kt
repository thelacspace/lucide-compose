package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MousePointer2Off") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.1f, 6.25f)
                lineTo(4.38f, 3.07f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, 1.31f)
                lineToRelative(3.17f, 7.71f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 2f)
                lineTo(2f, 22f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(7.9f, 16.1f)
                lineToRelative(2.17f, 5.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.87f, -.04f)
                lineToRelative(2.03f, -5.58f)
                arcToRelative(3f, 3f, 0f, false, true, 1.8f, -1.8f)
                lineToRelative(5.71f, -2.08f)
                arcToRelative(1f, 1f, 0f, false, false, -.1f, -1.8f)
                lineTo(16.1f, 7.9f)
            }
}

public val LucideIcons.All.MousePointer2OffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MousePointer2Off: ImageVector
    @Composable get() = MousePointer2OffDefinition.asImageVector()
