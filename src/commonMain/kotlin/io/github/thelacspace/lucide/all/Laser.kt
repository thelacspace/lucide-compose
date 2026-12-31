package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Laser") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(13f, 8f)
                lineToRelative(.95f, -.95f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.95f, 16.95f)
                lineTo(13f, 16f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineToRelative(-9f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 12f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.05f, 16.95f)
                lineTo(5f, 16f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5f, 8f)
                lineToRelative(-.95f, -.95f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 19f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 7f)
                verticalLineTo(5f)
            }
}

public val LucideIcons.All.LaserDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Laser: ImageVector
    @Composable get() = LaserDefinition.asImageVector()
