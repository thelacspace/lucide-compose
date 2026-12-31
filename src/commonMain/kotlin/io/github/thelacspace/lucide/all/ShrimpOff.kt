package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ShrimpOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 2f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, 3.227f, 1.798f)
                lineToRelative(6.17f, -.561f)
                arcTo(1f, 1f, 0f, true, true, 19.614f, 8f)
                horizontalLineTo(13.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 20f)
                curveToRelative(-.5f, .5f, -1.12f, 1f, -2.5f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -5f)
                horizontalLineTo(12f)
                arcToRelative(7f, 7f, 0f, false, false, 3.283f, -.817f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 22f)
                curveToRelative(-.5f, -.5f, -1.12f, -1f, -2.5f, -1f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -5.63f, -3.25f)
                arcToRelative(6.44f, 6.44f, 0f, false, true, 5.236f, -9.744f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.04f, 12.54f)
                arcTo(7f, 7f, 0f, false, false, 19f, 9f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 16f)
                curveToRelative(-2f, 0f, -4.5f, -4f, -4f, -6f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.43f, 9.33f)
                arcTo(8.5f, 8.5f, 0f, false, false, 10f, 16f)
            }
}

public val LucideIcons.All.ShrimpOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ShrimpOff: ImageVector
    @Composable get() = ShrimpOffDefinition.asImageVector()
