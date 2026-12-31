package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterH") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(18f, 20f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 20f)
                verticalLineTo(4f)
            }
}

public val LucideIcons.All.LetterHDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterH: ImageVector
    @Composable get() = LetterHDefinition.asImageVector()


@Deprecated("Renamed to LetterH. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LetterHDefinition", "io.github.thelacspace.lucide.all.LetterHDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.HeadingDefinition: LucideIconDefinition
    get() = LetterHDefinition

@Deprecated("Renamed to LetterH. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LetterH", "io.github.thelacspace.lucide.all.LetterH"), DeprecationLevel.WARNING)
public val LucideIcons.All.Heading: ImageVector
    @Composable get() = LetterH
