package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("StairsArrowUpRight") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 3f)
                lineTo(3f, 9f)
            }
}

public val LucideIcons.All.StairsArrowUpRightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.StairsArrowUpRight: ImageVector
    @Composable get() = StairsArrowUpRightDefinition.asImageVector()
