package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownRight") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 15f)
                lineTo(9f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 15f)
                horizontalLineToRelative(6f)
                verticalLineTo(9f)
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

public val LucideIcons.All.SquareArrowDownRightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownRight: ImageVector
    @Composable get() = SquareArrowDownRightDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowDownRight. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownRightDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownRightDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownRightSquareDefinition: LucideIconDefinition
    get() = SquareArrowDownRightDefinition

@Deprecated("Renamed to SquareArrowDownRight. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownRight", "io.github.thelacspace.lucide.all.SquareArrowDownRight"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownRightSquare: ImageVector
    @Composable get() = SquareArrowDownRight
