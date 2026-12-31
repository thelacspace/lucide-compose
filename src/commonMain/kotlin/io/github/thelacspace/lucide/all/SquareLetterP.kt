package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareLetterP") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, false, -.5f, .5f)
                verticalLineTo(16f)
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

public val LucideIcons.All.SquareLetterPDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareLetterP: ImageVector
    @Composable get() = SquareLetterPDefinition.asImageVector()


@Deprecated("Renamed to SquareLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterPDefinition", "io.github.thelacspace.lucide.all.SquareLetterPDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingSquareDefinition: LucideIconDefinition
    get() = SquareLetterPDefinition

@Deprecated("Renamed to SquareLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterP", "io.github.thelacspace.lucide.all.SquareLetterP"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingSquare: ImageVector
    @Composable get() = SquareLetterP


@Deprecated("Renamed to SquareLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterPDefinition", "io.github.thelacspace.lucide.all.SquareLetterPDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareParkingDefinition: LucideIconDefinition
    get() = SquareLetterPDefinition

@Deprecated("Renamed to SquareLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterP", "io.github.thelacspace.lucide.all.SquareLetterP"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareParking: ImageVector
    @Composable get() = SquareLetterP
