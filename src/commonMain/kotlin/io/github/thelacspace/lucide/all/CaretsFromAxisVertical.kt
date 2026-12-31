package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CaretsFromAxisVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.712f, 16.703f)
                arcTo(1f, 1f, 0f, false, true, 15.999f, 16f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.713f, -.703f)
                lineToRelative(3.99f, 3.991f)
                arcToRelative(1f, 1f, 0f, false, true, .001f, 1.424f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(6.288f, 16.703f)
                arcTo(1f, 1f, 0f, false, false, 8.001f, 16f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.713f, -.703f)
                lineToRelative(-3.99f, 3.991f)
                arcToRelative(1f, 1f, 0f, false, false, -.001f, 1.424f)
                close()
            }
}

public val LucideIcons.All.CaretsFromAxisVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CaretsFromAxisVertical: ImageVector
    @Composable get() = CaretsFromAxisVerticalDefinition.asImageVector()
