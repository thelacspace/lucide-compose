package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("StrokeLineJoinRound") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 21f)
                verticalLineToRelative(-2.002f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(8f)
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

public val LucideIcons.All.StrokeLineJoinRoundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.StrokeLineJoinRound: ImageVector
    @Composable get() = StrokeLineJoinRoundDefinition.asImageVector()
