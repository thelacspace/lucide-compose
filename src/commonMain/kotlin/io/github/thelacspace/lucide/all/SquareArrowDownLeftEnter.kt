package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownLeftEnter") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 4f)
                lineToRelative(-9f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 8.67f)
                verticalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(10.33f)
            }
}

public val LucideIcons.All.SquareArrowDownLeftEnterDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownLeftEnter: ImageVector
    @Composable get() = SquareArrowDownLeftEnterDefinition.asImageVector()
