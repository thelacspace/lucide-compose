package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SixteenthNotes") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 16f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.28f, -.96f)
                lineToRelative(-10f, 2.917f)
                arcToRelative(1f, 1f, 0f, false, false, -.72f, .96f)
                verticalLineTo(19f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 6f)
                lineTo(9f, 9.5f)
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

public val LucideIcons.All.SixteenthNotesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SixteenthNotes: ImageVector
    @Composable get() = SixteenthNotesDefinition.asImageVector()


@Deprecated("Renamed to SixteenthNotes. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SixteenthNotesDefinition", "io.github.thelacspace.lucide.all.SixteenthNotesDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Music4Definition: LucideIconDefinition
    get() = SixteenthNotesDefinition

@Deprecated("Renamed to SixteenthNotes. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SixteenthNotes", "io.github.thelacspace.lucide.all.SixteenthNotes"), DeprecationLevel.WARNING)
public val LucideIcons.All.Music4: ImageVector
    @Composable get() = SixteenthNotes
