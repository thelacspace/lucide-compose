package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CaretsToAxisVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.288f, 16.703f)
                arcTo(1f, 1f, 0f, false, false, 22f, 16f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.712f, -.703f)
                lineToRelative(-3.99f, 3.991f)
                arcToRelative(1f, 1f, 0f, false, false, -.001f, 1.424f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(3.712f, 16.703f)
                arcTo(1f, 1f, 0f, false, true, 2f, 16f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.712f, -.703f)
                lineToRelative(3.99f, 3.991f)
                arcToRelative(1f, 1f, 0f, false, true, .001f, 1.424f)
                close()
            }
}

public val LucideIcons.All.CaretsToAxisVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CaretsToAxisVertical: ImageVector
    @Composable get() = CaretsToAxisVerticalDefinition.asImageVector()
