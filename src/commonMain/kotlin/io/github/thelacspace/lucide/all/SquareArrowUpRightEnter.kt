package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowUpRightEnter") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineTo(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 15.33f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8.67f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(4f, 20f)
                lineToRelative(9f, -9f)
            }
}

public val LucideIcons.All.SquareArrowUpRightEnterDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowUpRightEnter: ImageVector
    @Composable get() = SquareArrowUpRightEnterDefinition.asImageVector()
