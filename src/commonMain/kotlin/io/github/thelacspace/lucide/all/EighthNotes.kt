package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("EighthNotes") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 16f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.28f, -.96f)
                lineToRelative(-10f, 2.917f)
                arcToRelative(1f, 1f, 0f, false, false, -.72f, .96f)
                verticalLineTo(19f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 16.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 19.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.EighthNotesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.EighthNotes: ImageVector
    @Composable get() = EighthNotesDefinition.asImageVector()


@Deprecated("Renamed to EighthNotes. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EighthNotesDefinition", "io.github.thelacspace.lucide.all.EighthNotesDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MusicDefinition: LucideIconDefinition
    get() = EighthNotesDefinition

@Deprecated("Renamed to EighthNotes. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EighthNotes", "io.github.thelacspace.lucide.all.EighthNotes"), DeprecationLevel.WARNING)
public val LucideIcons.All.Music: ImageVector
    @Composable get() = EighthNotes
