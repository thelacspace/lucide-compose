package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Grid3x3") { strokeWidth ->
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
            lucidePath(strokeWidth) {
                moveTo(3f, 9f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 15f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 3f)
                verticalLineToRelative(18f)
            }
}

public val LucideIcons.All.Grid3x3Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Grid3x3: ImageVector
    @Composable get() = Grid3x3Definition.asImageVector()


@Deprecated("Renamed to Grid3x3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x3Definition", "io.github.thelacspace.lucide.all.Grid3x3Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.GridDefinition: LucideIconDefinition
    get() = Grid3x3Definition

@Deprecated("Renamed to Grid3x3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x3", "io.github.thelacspace.lucide.all.Grid3x3"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid: ImageVector
    @Composable get() = Grid3x3


@Deprecated("Renamed to Grid3x3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x3Definition", "io.github.thelacspace.lucide.all.Grid3x3Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid3X3Definition: LucideIconDefinition
    get() = Grid3x3Definition

@Deprecated("Renamed to Grid3x3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x3", "io.github.thelacspace.lucide.all.Grid3x3"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid3X3: ImageVector
    @Composable get() = Grid3x3
