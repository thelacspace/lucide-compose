package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareKanban") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.0f, 3.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 7f)
                verticalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 7f)
                verticalLineToRelative(9f)
            }
}

public val LucideIcons.All.SquareKanbanDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareKanban: ImageVector
    @Composable get() = SquareKanbanDefinition.asImageVector()


@Deprecated("Renamed to SquareKanban. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareKanbanDefinition", "io.github.thelacspace.lucide.all.SquareKanbanDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.KanbanSquareDefinition: LucideIconDefinition
    get() = SquareKanbanDefinition

@Deprecated("Renamed to SquareKanban. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareKanban", "io.github.thelacspace.lucide.all.SquareKanban"), DeprecationLevel.WARNING)
public val LucideIcons.All.KanbanSquare: ImageVector
    @Composable get() = SquareKanban
