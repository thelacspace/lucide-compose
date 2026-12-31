package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SlidersVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 8f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 21f)
                verticalLineToRelative(-9f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 16f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 12f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 21f)
                verticalLineToRelative(-5f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 14f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 10f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 21f)
                verticalLineToRelative(-7f)
            }
}

public val LucideIcons.All.SlidersVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SlidersVertical: ImageVector
    @Composable get() = SlidersVerticalDefinition.asImageVector()


@Deprecated("Renamed to SlidersVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SlidersVerticalDefinition", "io.github.thelacspace.lucide.all.SlidersVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SlidersDefinition: LucideIconDefinition
    get() = SlidersVerticalDefinition

@Deprecated("Renamed to SlidersVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SlidersVertical", "io.github.thelacspace.lucide.all.SlidersVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.Sliders: ImageVector
    @Composable get() = SlidersVertical
