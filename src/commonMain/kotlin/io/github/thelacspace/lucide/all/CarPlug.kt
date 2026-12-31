package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CarPlug") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.916f, 17f)
                horizontalLineTo(15f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 17f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, -1.9f)
                arcTo(112f, 112f, 0f, false, false, 16f, 10f)
                arcToRelative(109f, 109f, 0f, false, false, -2.2f, -2.3f)
                curveToRelative(-.5f, -.4f, -1.1f, -.7f, -1.8f, -.7f)
                horizontalLineTo(5f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -.713f, .2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 13f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 21f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 13f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 17.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.CarPlugDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CarPlug: ImageVector
    @Composable get() = CarPlugDefinition.asImageVector()
