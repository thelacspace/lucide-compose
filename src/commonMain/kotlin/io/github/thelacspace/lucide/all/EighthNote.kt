package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("EighthNote") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(19f, 6f)
                lineToRelative(-5.2f, -3.9f)
                arcToRelative(.5f, .5f, 0f, false, false, -.8f, .4f)
                verticalLineTo(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 18.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
}

public val LucideIcons.All.EighthNoteDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.EighthNote: ImageVector
    @Composable get() = EighthNoteDefinition.asImageVector()


@Deprecated("Renamed to EighthNote. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EighthNoteDefinition", "io.github.thelacspace.lucide.all.EighthNoteDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Music2Definition: LucideIconDefinition
    get() = EighthNoteDefinition

@Deprecated("Renamed to EighthNote. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EighthNote", "io.github.thelacspace.lucide.all.EighthNote"), DeprecationLevel.WARNING)
public val LucideIcons.All.Music2: ImageVector
    @Composable get() = EighthNote
