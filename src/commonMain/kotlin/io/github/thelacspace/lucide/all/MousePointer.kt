package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MousePointer") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.79f, 14.52f)
                arcToRelative(3f, 3f, 0f, false, true, 1.73f, -1.73f)
                lineToRelative(4.98f, -1.92f)
                arcToRelative(1f, 1f, 0f, false, false, -.13f, -1.8f)
                lineToRelative(-15f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, 1.3f)
                lineToRelative(6f, 15f)
                arcToRelative(1f, 1f, 0f, false, false, 1.86f, -.01f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(13.47f, 13.47f)
                lineTo(21f, 21f)
            }
}

public val LucideIcons.All.MousePointerDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MousePointer: ImageVector
    @Composable get() = MousePointerDefinition.asImageVector()
