package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ArrowUpNarrowWide") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(3f, 8f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 4f)
                verticalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 12f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 16f)
                horizontalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 20f)
                horizontalLineToRelative(10f)
            }
}

public val LucideIcons.All.ArrowUpNarrowWideDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ArrowUpNarrowWide: ImageVector
    @Composable get() = ArrowUpNarrowWideDefinition.asImageVector()


@Deprecated("Renamed to ArrowUpNarrowWide. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowUpNarrowWideDefinition", "io.github.thelacspace.lucide.all.ArrowUpNarrowWideDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SortAscDefinition: LucideIconDefinition
    get() = ArrowUpNarrowWideDefinition

@Deprecated("Renamed to ArrowUpNarrowWide. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowUpNarrowWide", "io.github.thelacspace.lucide.all.ArrowUpNarrowWide"), DeprecationLevel.WARNING)
public val LucideIcons.All.SortAsc: ImageVector
    @Composable get() = ArrowUpNarrowWide
