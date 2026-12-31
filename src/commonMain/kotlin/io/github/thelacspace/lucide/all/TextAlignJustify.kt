package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TextAlignJustify") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 5f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 19f)
                horizontalLineToRelative(18f)
            }
}

public val LucideIcons.All.TextAlignJustifyDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TextAlignJustify: ImageVector
    @Composable get() = TextAlignJustifyDefinition.asImageVector()


@Deprecated("Renamed to TextAlignJustify. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextAlignJustifyDefinition", "io.github.thelacspace.lucide.all.TextAlignJustifyDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlignJustifyDefinition: LucideIconDefinition
    get() = TextAlignJustifyDefinition

@Deprecated("Renamed to TextAlignJustify. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextAlignJustify", "io.github.thelacspace.lucide.all.TextAlignJustify"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlignJustify: ImageVector
    @Composable get() = TextAlignJustify
