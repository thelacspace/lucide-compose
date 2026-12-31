package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonCycling") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 17.5f)
                verticalLineToRelative(-2.672f)
                arcToRelative(2f, 2f, 0f, false, false, -.586f, -1.414f)
                lineToRelative(-2.006f, -2.006f)
                arcToRelative(.5f, .5f, 0f, false, true, .053f, -.754f)
                lineToRelative(3.116f, -2.337f)
                arcToRelative(.5f, .5f, 0f, false, true, .716f, .123f)
                lineToRelative(1.113f, 1.67f)
                arcToRelative(2f, 2f, 0f, false, false, 1.664f, .89f)
                horizontalLineTo(17f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 5.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 17.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7.0f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 17.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7.0f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7.0f, 0f)
            }
}

public val LucideIcons.All.PersonCyclingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonCycling: ImageVector
    @Composable get() = PersonCyclingDefinition.asImageVector()


@Deprecated("Renamed to PersonCycling. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PersonCyclingDefinition", "io.github.thelacspace.lucide.all.PersonCyclingDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BikeDefinition: LucideIconDefinition
    get() = PersonCyclingDefinition

@Deprecated("Renamed to PersonCycling. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PersonCycling", "io.github.thelacspace.lucide.all.PersonCycling"), DeprecationLevel.WARNING)
public val LucideIcons.All.Bike: ImageVector
    @Composable get() = PersonCycling
