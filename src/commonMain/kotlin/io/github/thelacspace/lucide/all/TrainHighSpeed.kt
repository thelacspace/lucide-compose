package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TrainHighSpeed") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                horizontalLineToRelative(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 3f)
                curveToRelative(4f, 0f, 11f, 0f, 18f, 7f)
                curveToRelative(2f, 2f, 4f, 7f, -2f, 7f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 9f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 4f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 4f)
                curveToRelative(0f, 4f, 3f, 7f, 11f, 7f)
            }
}

public val LucideIcons.All.TrainHighSpeedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TrainHighSpeed: ImageVector
    @Composable get() = TrainHighSpeedDefinition.asImageVector()
