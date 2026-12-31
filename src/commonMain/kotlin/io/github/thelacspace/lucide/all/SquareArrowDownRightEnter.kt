package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownRightEnter") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 7f)
                verticalLineToRelative(6f)
                horizontalLineTo(7f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(4f, 4f)
                lineToRelative(9f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.67f, 3f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.67f)
            }
}

public val LucideIcons.All.SquareArrowDownRightEnterDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownRightEnter: ImageVector
    @Composable get() = SquareArrowDownRightEnterDefinition.asImageVector()
