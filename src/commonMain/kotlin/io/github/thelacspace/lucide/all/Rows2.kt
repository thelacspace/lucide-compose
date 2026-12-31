package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Rows2") { strokeWidth ->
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
                moveTo(3f, 12f)
                horizontalLineToRelative(18f)
            }
}

public val LucideIcons.All.Rows2Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Rows2: ImageVector
    @Composable get() = Rows2Definition.asImageVector()


@Deprecated("Renamed to Rows2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Rows2Definition", "io.github.thelacspace.lucide.all.Rows2Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.RowsDefinition: LucideIconDefinition
    get() = Rows2Definition

@Deprecated("Renamed to Rows2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Rows2", "io.github.thelacspace.lucide.all.Rows2"), DeprecationLevel.WARNING)
public val LucideIcons.All.Rows: ImageVector
    @Composable get() = Rows2
