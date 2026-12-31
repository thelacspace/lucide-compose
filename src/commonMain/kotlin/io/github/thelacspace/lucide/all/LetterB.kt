package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterB") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
            }
}

public val LucideIcons.All.LetterBDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterB: ImageVector
    @Composable get() = LetterBDefinition.asImageVector()


@Deprecated("Renamed to LetterB. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LetterBDefinition", "io.github.thelacspace.lucide.all.LetterBDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BoldDefinition: LucideIconDefinition
    get() = LetterBDefinition

@Deprecated("Renamed to LetterB. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LetterB", "io.github.thelacspace.lucide.all.LetterB"), DeprecationLevel.WARNING)
public val LucideIcons.All.Bold: ImageVector
    @Composable get() = LetterB
