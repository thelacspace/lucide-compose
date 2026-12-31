package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareBookmark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 3f)
                verticalLineToRelative(7.751f)
                arcToRelative(.25f, .25f, 0f, false, false, .407f, .195f)
                lineToRelative(2.28f, -1.834f)
                arcToRelative(.5f, .5f, 0f, false, true, .627f, 0f)
                lineToRelative(2.28f, 1.834f)
                arcToRelative(.25f, .25f, 0f, false, false, .406f, -.195f)
                verticalLineTo(3f)
            }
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
}

public val LucideIcons.All.SquareBookmarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareBookmark: ImageVector
    @Composable get() = SquareBookmarkDefinition.asImageVector()


@Deprecated("Renamed to SquareBookmark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareBookmarkDefinition", "io.github.thelacspace.lucide.all.SquareBookmarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlbumDefinition: LucideIconDefinition
    get() = SquareBookmarkDefinition

@Deprecated("Renamed to SquareBookmark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareBookmark", "io.github.thelacspace.lucide.all.SquareBookmark"), DeprecationLevel.WARNING)
public val LucideIcons.All.Album: ImageVector
    @Composable get() = SquareBookmark
