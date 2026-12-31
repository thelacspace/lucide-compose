package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Engine") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 3f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 3f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 10f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 13f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 1.6f, .8f)
                lineToRelative(.3f, .4f)
                arcToRelative(2f, 2f, 0f, false, false, 1.6f, .8f)
                horizontalLineToRelative(2.264f)
                arcToRelative(2f, 2f, 0f, false, false, 1.789f, -1.106f)
                lineToRelative(1.67f, -3.341f)
                arcToRelative(1f, 1f, 0f, false, true, .895f, -.553f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -.8f, -.4f)
                lineToRelative(-.9f, -1.2f)
                arcTo(1f, 1f, 0f, false, false, 15f, 7f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -.8f, .4f)
                lineToRelative(-.9f, 1.2f)
                arcToRelative(1f, 1f, 0f, false, true, -.8f, .4f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
}

public val LucideIcons.All.EngineDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Engine: ImageVector
    @Composable get() = EngineDefinition.asImageVector()
