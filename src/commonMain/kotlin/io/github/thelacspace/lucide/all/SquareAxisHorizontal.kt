package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareAxisHorizontal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 16f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 8f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineTo(2f)
            }
}

public val LucideIcons.All.SquareAxisHorizontalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareAxisHorizontal: ImageVector
    @Composable get() = SquareAxisHorizontalDefinition.asImageVector()


@Deprecated("Renamed to SquareAxisHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisHorizontalDefinition", "io.github.thelacspace.lucide.all.SquareAxisHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SplitSquareVerticalDefinition: LucideIconDefinition
    get() = SquareAxisHorizontalDefinition

@Deprecated("Renamed to SquareAxisHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisHorizontal", "io.github.thelacspace.lucide.all.SquareAxisHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.SplitSquareVertical: ImageVector
    @Composable get() = SquareAxisHorizontal


@Deprecated("Renamed to SquareAxisHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisHorizontalDefinition", "io.github.thelacspace.lucide.all.SquareAxisHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareSplitVerticalDefinition: LucideIconDefinition
    get() = SquareAxisHorizontalDefinition

@Deprecated("Renamed to SquareAxisHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisHorizontal", "io.github.thelacspace.lucide.all.SquareAxisHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareSplitVertical: ImageVector
    @Composable get() = SquareAxisHorizontal
