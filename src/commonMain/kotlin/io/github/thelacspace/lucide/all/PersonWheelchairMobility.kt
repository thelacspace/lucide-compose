package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonWheelchairMobility") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.76f, 17.5f)
                arcToRelative(5f, 5f, 0f, false, false, -6.88f, -6f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 19f)
                verticalLineToRelative(-5.78f)
                arcToRelative(1f, 1f, 0f, false, false, -1.196f, -.98f)
                lineTo(13f, 13f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.24f, 14.5f)
                arcToRelative(5f, 5f, 0f, false, false, 6.88f, 6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5f, 8f)
                lineToRelative(2.527f, -2.527f)
                arcToRelative(1f, 1f, 0f, false, true, 1.091f, -.215f)
                lineToRelative(4.802f, 2f)
                arcToRelative(.5f, .5f, 0f, false, true, .215f, .753f)
                lineTo(11.14f, 11.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonWheelchairMobilityDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonWheelchairMobility: ImageVector
    @Composable get() = PersonWheelchairMobilityDefinition.asImageVector()


@Deprecated("Renamed to PersonWheelchairMobility. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PersonWheelchairMobilityDefinition", "io.github.thelacspace.lucide.all.PersonWheelchairMobilityDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AccessibilityDefinition: LucideIconDefinition
    get() = PersonWheelchairMobilityDefinition

@Deprecated("Renamed to PersonWheelchairMobility. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PersonWheelchairMobility", "io.github.thelacspace.lucide.all.PersonWheelchairMobility"), DeprecationLevel.WARNING)
public val LucideIcons.All.Accessibility: ImageVector
    @Composable get() = PersonWheelchairMobility
