package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CarZap") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(13f, 2f)
                lineToRelative(-3f, 5f)
                horizontalLineToRelative(4f)
                lineToRelative(-3f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 17f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, -1.9f)
                arcToRelative(97f, 97f, 0f, false, false, -3.739f, -.927f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 7f)
                horizontalLineTo(5f)
                curveToRelative(-.6f, 0f, -1.1f, .4f, -1.4f, .9f)
                lineToRelative(-1.4f, 2.9f)
                arcTo(3.7f, 3.7f, 0f, false, false, 2f, 12f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 17f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 17.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 17.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.CarZapDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CarZap: ImageVector
    @Composable get() = CarZapDefinition.asImageVector()
