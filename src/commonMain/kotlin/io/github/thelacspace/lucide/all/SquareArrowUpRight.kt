package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowUpRight") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 15f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 15f)
                lineToRelative(6f, -6f)
            }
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
}

public val LucideIcons.All.SquareArrowUpRightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowUpRight: ImageVector
    @Composable get() = SquareArrowUpRightDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowUpRight. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowUpRightDefinition", "io.github.thelacspace.lucide.all.SquareArrowUpRightDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowUpRightSquareDefinition: LucideIconDefinition
    get() = SquareArrowUpRightDefinition

@Deprecated("Renamed to SquareArrowUpRight. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowUpRight", "io.github.thelacspace.lucide.all.SquareArrowUpRight"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowUpRightSquare: ImageVector
    @Composable get() = SquareArrowUpRight
