package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("StrokeLineJoinBevel") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 21f)
                verticalLineToRelative(-2.002f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                horizontalLineToRelative(8.002f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 1.704f, .706f)
                lineToRelative(7.588f, 7.588f)
                arcTo(2.4f, 2.4f, 0f, false, true, 21f, 12.998f)
                verticalLineTo(21f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 13f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 13f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
            }
}

public val LucideIcons.All.StrokeLineJoinBevelDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.StrokeLineJoinBevel: ImageVector
    @Composable get() = StrokeLineJoinBevelDefinition.asImageVector()
