package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownLeftExit") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 21f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(3f, 21f)
                lineToRelative(9f, -9f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 21f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6f)
            }
}

public val LucideIcons.All.SquareArrowDownLeftExitDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownLeftExit: ImageVector
    @Composable get() = SquareArrowDownLeftExitDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownLeftExitDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownLeftExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownLeftFromSquareDefinition: LucideIconDefinition
    get() = SquareArrowDownLeftExitDefinition

@Deprecated("Renamed to SquareArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownLeftExit", "io.github.thelacspace.lucide.all.SquareArrowDownLeftExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownLeftFromSquare: ImageVector
    @Composable get() = SquareArrowDownLeftExit


@Deprecated("Renamed to SquareArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownLeftExitDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownLeftExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareArrowOutDownLeftDefinition: LucideIconDefinition
    get() = SquareArrowDownLeftExitDefinition

@Deprecated("Renamed to SquareArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownLeftExit", "io.github.thelacspace.lucide.all.SquareArrowDownLeftExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareArrowOutDownLeft: ImageVector
    @Composable get() = SquareArrowDownLeftExit
