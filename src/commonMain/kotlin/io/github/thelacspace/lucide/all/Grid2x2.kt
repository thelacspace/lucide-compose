package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Grid2x2") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                horizontalLineToRelative(18f)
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

public val LucideIcons.All.Grid2x2Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Grid2x2: ImageVector
    @Composable get() = Grid2x2Definition.asImageVector()


@Deprecated("Renamed to Grid2x2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid2x2Definition", "io.github.thelacspace.lucide.all.Grid2x2Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid2X2Definition: LucideIconDefinition
    get() = Grid2x2Definition

@Deprecated("Renamed to Grid2x2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid2x2", "io.github.thelacspace.lucide.all.Grid2x2"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid2X2: ImageVector
    @Composable get() = Grid2x2
