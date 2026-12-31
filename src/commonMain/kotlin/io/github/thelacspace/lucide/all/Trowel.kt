package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Trowel") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.612f, 6.64f)
                arcTo(1.414f, 1.414f, 0f, false, false, 11f, 9f)
                lineToRelative(6f, 6f)
                arcToRelative(1.414f, 1.414f, 0f, false, false, 2.36f, -.612f)
                lineToRelative(2.602f, -9.113f)
                arcToRelative(1f, 1f, 0f, false, false, -1.237f, -1.237f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(5.627f, 19.373f)
                arcToRelative(1f, 1f, 0f, false, true, -3f, -3f)
                lineToRelative(2.746f, -2.746f)
                arcToRelative(1f, 1f, 0f, false, true, 3f, 3f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(8.379f, 13.621f)
                lineTo(9f, 13f)
                arcToRelative(1.414f, 1.414f, 0f, false, true, 2f, 0f)
                arcToRelative(1.414f, 1.414f, 0f, false, false, 2f, 0f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.TrowelDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Trowel: ImageVector
    @Composable get() = TrowelDefinition.asImageVector()
