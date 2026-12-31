package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SavePen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.33f, 13f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.363f, 17.634f)
                arcToRelative(2f, 2f, 0f, false, false, -.506f, .854f)
                lineToRelative(-.837f, 2.87f)
                arcToRelative(.5f, .5f, 0f, false, false, .62f, .62f)
                lineToRelative(2.87f, -.837f)
                arcToRelative(2f, 2f, 0f, false, false, .854f, -.506f)
                lineToRelative(4.013f, -4.009f)
                arcToRelative(1f, 1f, 0f, true, false, -3.004f, -3.004f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(10.2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.4f, .6f)
                lineToRelative(3.8f, 3.8f)
                arcToRelative(2f, 2f, 0f, false, true, .6f, 1.4f)
                verticalLineToRelative(.3f)
            }
}

public val LucideIcons.All.SavePenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SavePen: ImageVector
    @Composable get() = SavePenDefinition.asImageVector()
