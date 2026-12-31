package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDown") { strokeWidth ->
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
                moveTo(12f, 8f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 12f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.SquareArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDown: ImageVector
    @Composable get() = SquareArrowDownDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownSquareDefinition: LucideIconDefinition
    get() = SquareArrowDownDefinition

@Deprecated("Renamed to SquareArrowDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDown", "io.github.thelacspace.lucide.all.SquareArrowDown"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownSquare: ImageVector
    @Composable get() = SquareArrowDown
