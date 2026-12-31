package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("StrokeLineCapRound") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.99f, 12f)
                horizontalLineTo(14f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 4f)
                horizontalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 12f)
                horizontalLineToRelative(2f)
            }
}

public val LucideIcons.All.StrokeLineCapRoundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.StrokeLineCapRound: ImageVector
    @Composable get() = StrokeLineCapRoundDefinition.asImageVector()
