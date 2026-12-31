package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareLetterPOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, false, -.5f, .5f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.343f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.657f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 22f)
                lineTo(2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.586f, 3.586f)
                arcTo(2f, 2f, 0f, false, true, 5f, 3f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -.586f, 1.414f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 14.657f)
                verticalLineTo(16f)
            }
}

public val LucideIcons.All.SquareLetterPOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareLetterPOff: ImageVector
    @Composable get() = SquareLetterPOffDefinition.asImageVector()


@Deprecated("Renamed to SquareLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterPOffDefinition", "io.github.thelacspace.lucide.all.SquareLetterPOffDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingSquareOffDefinition: LucideIconDefinition
    get() = SquareLetterPOffDefinition

@Deprecated("Renamed to SquareLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterPOff", "io.github.thelacspace.lucide.all.SquareLetterPOff"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingSquareOff: ImageVector
    @Composable get() = SquareLetterPOff


@Deprecated("Renamed to SquareLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterPOffDefinition", "io.github.thelacspace.lucide.all.SquareLetterPOffDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareParkingOffDefinition: LucideIconDefinition
    get() = SquareLetterPOffDefinition

@Deprecated("Renamed to SquareLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterPOff", "io.github.thelacspace.lucide.all.SquareLetterPOff"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareParkingOff: ImageVector
    @Composable get() = SquareLetterPOff
