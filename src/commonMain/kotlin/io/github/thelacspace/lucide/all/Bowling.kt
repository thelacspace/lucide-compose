package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Bowling") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 14f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.09f, 6.07f)
                arcToRelative(8f, 8f, 0f, true, false, .32f, 15.81f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 5f)
                curveToRelative(0f, 1.5f, 1f, 2f, 1f, 4f)
                reflectiveCurveToRelative(-2f, 4f, -2f, 7f)
                curveToRelative(0f, 3.057f, 1.11f, 4.945f, 1.633f, 5.666f)
                arcToRelative(.85f, .85f, 0f, false, false, .696f, .334f)
                horizontalLineToRelative(3.257f)
                arcToRelative(.85f, .85f, 0f, false, false, .68f, -.315f)
                curveTo(20.812f, 20.98f, 22f, 19.084f, 22f, 16f)
                curveToRelative(0f, -3f, -2f, -5f, -2f, -7f)
                reflectiveCurveToRelative(1f, -2.5f, 1f, -4f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 9f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 10f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.BowlingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Bowling: ImageVector
    @Composable get() = BowlingDefinition.asImageVector()
