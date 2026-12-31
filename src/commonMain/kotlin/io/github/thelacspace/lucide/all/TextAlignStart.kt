package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TextAlignStart") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 5f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 12f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 19f)
                horizontalLineTo(3f)
            }
}

public val LucideIcons.All.TextAlignStartDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TextAlignStart: ImageVector
    @Composable get() = TextAlignStartDefinition.asImageVector()


@Deprecated("Renamed to TextAlignStart. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextAlignStartDefinition", "io.github.thelacspace.lucide.all.TextAlignStartDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlignLeftDefinition: LucideIconDefinition
    get() = TextAlignStartDefinition

@Deprecated("Renamed to TextAlignStart. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextAlignStart", "io.github.thelacspace.lucide.all.TextAlignStart"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlignLeft: ImageVector
    @Composable get() = TextAlignStart


@Deprecated("Renamed to TextAlignStart. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextAlignStartDefinition", "io.github.thelacspace.lucide.all.TextAlignStartDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.TextDefinition: LucideIconDefinition
    get() = TextAlignStartDefinition

@Deprecated("Renamed to TextAlignStart. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextAlignStart", "io.github.thelacspace.lucide.all.TextAlignStart"), DeprecationLevel.WARNING)
public val LucideIcons.All.Text: ImageVector
    @Composable get() = TextAlignStart
