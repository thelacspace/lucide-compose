package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonEllipse") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                verticalLineToRelative(5.077f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14f, 18f)
                lineToRelative(-.097f, -.679f)
                arcTo(13.6f, 13.6f, 0f, false, false, 12f, 12.077f)
                arcToRelative(13.6f, 13.6f, 0f, false, false, -1.903f, 5.244f)
                lineTo(10f, 18f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.43f, 14.678f)
                curveTo(3.758f, 15.396f, 2f, 16.616f, 2f, 18f)
                curveToRelative(0f, 2.21f, 4.477f, 4f, 10f, 4f)
                reflectiveCurveToRelative(10f, -1.79f, 10f, -4f)
                curveToRelative(0f, -1.384f, -1.758f, -2.604f, -4.43f, -3.322f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 11f)
                reflectiveCurveToRelative(1.932f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 4f, 4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.0f, 3.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonEllipseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonEllipse: ImageVector
    @Composable get() = PersonEllipseDefinition.asImageVector()
