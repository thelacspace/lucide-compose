package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareKanbanPlus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.354f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7.354f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 18f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 7f)
                verticalLineToRelative(4.536f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 21f)
                verticalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 7f)
                verticalLineToRelative(7f)
            }
}

public val LucideIcons.All.SquareKanbanPlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareKanbanPlus: ImageVector
    @Composable get() = SquareKanbanPlusDefinition.asImageVector()
