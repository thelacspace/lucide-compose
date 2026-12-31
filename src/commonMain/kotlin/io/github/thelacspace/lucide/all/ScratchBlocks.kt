package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ScratchBlocks") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5.586f)
                arcToRelative(1f, 1f, 0f, false, false, -.707f, .293f)
                lineToRelative(-1.414f, 1.414f)
                arcToRelative(1f, 1f, 0f, false, true, -.707f, .293f)
                horizontalLineTo(8.414f)
                arcToRelative(1f, 1f, 0f, false, true, -.707f, -.293f)
                lineToRelative(-1.414f, -1.414f)
                arcTo(1f, 1f, 0f, false, false, 5.586f, 20f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5.286f)
                curveToRelative(0f, -.394f, .11f, -.785f, .36f, -1.09f)
                arcToRelative(6f, 6f, 0f, false, true, 9.168f, -.133f)
                curveTo(12.996f, 4.6f, 13.637f, 5f, 14.35f, 5f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 12f)
                horizontalLineToRelative(-7.586f)
                arcToRelative(1f, 1f, 0f, false, false, -.707f, .293f)
                lineToRelative(-1.414f, 1.414f)
                arcToRelative(1f, 1f, 0f, false, true, -.707f, .293f)
                horizontalLineTo(8.414f)
                arcToRelative(1f, 1f, 0f, false, true, -.707f, -.293f)
                lineToRelative(-1.414f, -1.414f)
                arcTo(1f, 1f, 0f, false, false, 5.586f, 12f)
                horizontalLineTo(3f)
            }
}

public val LucideIcons.All.ScratchBlocksDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ScratchBlocks: ImageVector
    @Composable get() = ScratchBlocksDefinition.asImageVector()
