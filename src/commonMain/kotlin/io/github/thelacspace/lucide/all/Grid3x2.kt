package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Grid3x2") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 3f)
                verticalLineToRelative(18f)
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

public val LucideIcons.All.Grid3x2Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Grid3x2: ImageVector
    @Composable get() = Grid3x2Definition.asImageVector()


@Deprecated("Renamed to Grid3x2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x2Definition", "io.github.thelacspace.lucide.all.Grid3x2Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid3X2Definition: LucideIconDefinition
    get() = Grid3x2Definition

@Deprecated("Renamed to Grid3x2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x2", "io.github.thelacspace.lucide.all.Grid3x2"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid3X2: ImageVector
    @Composable get() = Grid3x2
