package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterPOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, false, -.5f, .5f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.652f, 21.31f)
                arcTo(10f, 10f, 0f, false, true, 2.691f, 8.348f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 22f)
                lineTo(2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.929f, 4.929f)
                arcToRelative(10f, 10f, 0f, false, true, 16.729f, 4.483f)
                arcToRelative(10f, 10f, 0f, false, true, -2.588f, 9.658f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 14.657f)
                verticalLineTo(16f)
            }
}

public val LucideIcons.All.CircleLetterPOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterPOff: ImageVector
    @Composable get() = CircleLetterPOffDefinition.asImageVector()


@Deprecated("Renamed to CircleLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterPOffDefinition", "io.github.thelacspace.lucide.all.CircleLetterPOffDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleParkingOffDefinition: LucideIconDefinition
    get() = CircleLetterPOffDefinition

@Deprecated("Renamed to CircleLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterPOff", "io.github.thelacspace.lucide.all.CircleLetterPOff"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleParkingOff: ImageVector
    @Composable get() = CircleLetterPOff


@Deprecated("Renamed to CircleLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterPOffDefinition", "io.github.thelacspace.lucide.all.CircleLetterPOffDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingCircleOffDefinition: LucideIconDefinition
    get() = CircleLetterPOffDefinition

@Deprecated("Renamed to CircleLetterPOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterPOff", "io.github.thelacspace.lucide.all.CircleLetterPOff"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingCircleOff: ImageVector
    @Composable get() = CircleLetterPOff
