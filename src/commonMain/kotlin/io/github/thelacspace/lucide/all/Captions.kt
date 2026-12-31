package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Captions") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.0f, 5.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 15f)
                horizontalLineToRelative(4f)
                moveToRelative(4f, 0f)
                horizontalLineToRelative(2f)
                moveTo(7f, 11f)
                horizontalLineToRelative(2f)
                moveToRelative(4f, 0f)
                horizontalLineToRelative(4f)
            }
}

public val LucideIcons.All.CaptionsDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Captions: ImageVector
    @Composable get() = CaptionsDefinition.asImageVector()


@Deprecated("Renamed to Captions. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CaptionsDefinition", "io.github.thelacspace.lucide.all.CaptionsDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SubtitlesDefinition: LucideIconDefinition
    get() = CaptionsDefinition

@Deprecated("Renamed to Captions. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Captions", "io.github.thelacspace.lucide.all.Captions"), DeprecationLevel.WARNING)
public val LucideIcons.All.Subtitles: ImageVector
    @Composable get() = Captions
