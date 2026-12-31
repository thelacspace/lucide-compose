package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ListIndentIncrease") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 5f)
                horizontalLineTo(11f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 12f)
                horizontalLineTo(11f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 19f)
                horizontalLineTo(11f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(3f, 8f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
            }
}

public val LucideIcons.All.ListIndentIncreaseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ListIndentIncrease: ImageVector
    @Composable get() = ListIndentIncreaseDefinition.asImageVector()


@Deprecated("Renamed to ListIndentIncrease. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ListIndentIncreaseDefinition", "io.github.thelacspace.lucide.all.ListIndentIncreaseDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.IndentDefinition: LucideIconDefinition
    get() = ListIndentIncreaseDefinition

@Deprecated("Renamed to ListIndentIncrease. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ListIndentIncrease", "io.github.thelacspace.lucide.all.ListIndentIncrease"), DeprecationLevel.WARNING)
public val LucideIcons.All.Indent: ImageVector
    @Composable get() = ListIndentIncrease


@Deprecated("Renamed to ListIndentIncrease. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ListIndentIncreaseDefinition", "io.github.thelacspace.lucide.all.ListIndentIncreaseDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.IndentIncreaseDefinition: LucideIconDefinition
    get() = ListIndentIncreaseDefinition

@Deprecated("Renamed to ListIndentIncrease. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ListIndentIncrease", "io.github.thelacspace.lucide.all.ListIndentIncrease"), DeprecationLevel.WARNING)
public val LucideIcons.All.IndentIncrease: ImageVector
    @Composable get() = ListIndentIncrease
