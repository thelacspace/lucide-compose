package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterP") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, false, -.5f, .5f)
                verticalLineTo(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterPDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterP: ImageVector
    @Composable get() = CircleLetterPDefinition.asImageVector()


@Deprecated("Renamed to CircleLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterPDefinition", "io.github.thelacspace.lucide.all.CircleLetterPDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleParkingDefinition: LucideIconDefinition
    get() = CircleLetterPDefinition

@Deprecated("Renamed to CircleLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterP", "io.github.thelacspace.lucide.all.CircleLetterP"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleParking: ImageVector
    @Composable get() = CircleLetterP


@Deprecated("Renamed to CircleLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterPDefinition", "io.github.thelacspace.lucide.all.CircleLetterPDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingCircleDefinition: LucideIconDefinition
    get() = CircleLetterPDefinition

@Deprecated("Renamed to CircleLetterP. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterP", "io.github.thelacspace.lucide.all.CircleLetterP"), DeprecationLevel.WARNING)
public val LucideIcons.All.ParkingCircle: ImageVector
    @Composable get() = CircleLetterP
