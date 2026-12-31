package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowUpLeftEnter") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15.33f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10.33f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 11f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 20f)
                lineToRelative(-9f, -9f)
            }
}

public val LucideIcons.All.SquareArrowUpLeftEnterDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowUpLeftEnter: ImageVector
    @Composable get() = SquareArrowUpLeftEnterDefinition.asImageVector()
