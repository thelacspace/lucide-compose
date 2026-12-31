package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ShipCargo") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 15f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.5f, 12f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.38f, 19f)
                curveToRelative(1.076f, -1.815f, 1.636f, -4.89f, 1.628f, -6.008f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -.992f)
                horizontalLineTo(3.984f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, .984f)
                curveToRelative(-.03f, 1.86f, .97f, 5.621f, 2.826f, 7.776f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 20f)
                curveToRelative(.6f, .5f, 1.2f, 1f, 2.5f, 1f)
                curveToRelative(2.5f, 0f, 2.5f, -2f, 5f, -2f)
                curveToRelative(1.3f, 0f, 1.9f, .5f, 2.5f, 1f)
                reflectiveCurveToRelative(1.2f, 1f, 2.5f, 1f)
                curveToRelative(2.5f, 0f, 2.5f, -2f, 5f, -2f)
                curveToRelative(1.3f, 0f, 1.9f, .5f, 2.5f, 1f)
            }
}

public val LucideIcons.All.ShipCargoDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ShipCargo: ImageVector
    @Composable get() = ShipCargoDefinition.asImageVector()
