package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CaretsFromAxisHorizontal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(16.703f, 6.288f)
                arcTo(1f, 1f, 0f, false, true, 16f, 8f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -.703f, -1.712f)
                lineToRelative(3.991f, -3.99f)
                arcToRelative(1f, 1f, 0f, false, true, 1.425f, -.001f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.298f, 17.712f)
                arcTo(1f, 1f, 0f, false, true, 8f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, .703f, 1.712f)
                lineToRelative(-3.991f, 3.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1.424f, .001f)
                close()
            }
}

public val LucideIcons.All.CaretsFromAxisHorizontalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CaretsFromAxisHorizontal: ImageVector
    @Composable get() = CaretsFromAxisHorizontalDefinition.asImageVector()
