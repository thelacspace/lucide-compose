package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownRightExit") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 11f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21f, 21f)
                lineToRelative(-9f, -9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 15f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
            }
}

public val LucideIcons.All.SquareArrowDownRightExitDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownRightExit: ImageVector
    @Composable get() = SquareArrowDownRightExitDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowDownRightExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownRightExitDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownRightExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownRightFromSquareDefinition: LucideIconDefinition
    get() = SquareArrowDownRightExitDefinition

@Deprecated("Renamed to SquareArrowDownRightExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownRightExit", "io.github.thelacspace.lucide.all.SquareArrowDownRightExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownRightFromSquare: ImageVector
    @Composable get() = SquareArrowDownRightExit


@Deprecated("Renamed to SquareArrowDownRightExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownRightExitDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownRightExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareArrowOutDownRightDefinition: LucideIconDefinition
    get() = SquareArrowDownRightExitDefinition

@Deprecated("Renamed to SquareArrowDownRightExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownRightExit", "io.github.thelacspace.lucide.all.SquareArrowDownRightExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareArrowOutDownRight: ImageVector
    @Composable get() = SquareArrowDownRightExit
