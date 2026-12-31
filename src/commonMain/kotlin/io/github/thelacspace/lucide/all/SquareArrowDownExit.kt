package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownExit") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 11f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.67f, 21f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(1.33f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 17f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.SquareArrowDownExitDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownExit: ImageVector
    @Composable get() = SquareArrowDownExitDefinition.asImageVector()
