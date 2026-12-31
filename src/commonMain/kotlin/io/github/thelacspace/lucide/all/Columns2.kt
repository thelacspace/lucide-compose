package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Columns2") { strokeWidth ->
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
                moveTo(12f, 3f)
                verticalLineToRelative(18f)
            }
}

public val LucideIcons.All.Columns2Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Columns2: ImageVector
    @Composable get() = Columns2Definition.asImageVector()


@Deprecated("Renamed to Columns2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Columns2Definition", "io.github.thelacspace.lucide.all.Columns2Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ColumnsDefinition: LucideIconDefinition
    get() = Columns2Definition

@Deprecated("Renamed to Columns2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Columns2", "io.github.thelacspace.lucide.all.Columns2"), DeprecationLevel.WARNING)
public val LucideIcons.All.Columns: ImageVector
    @Composable get() = Columns2
