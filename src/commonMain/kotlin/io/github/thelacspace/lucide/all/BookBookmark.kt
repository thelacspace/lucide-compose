package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BookBookmark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 2f)
                verticalLineToRelative(7.751f)
                arcToRelative(.25f, .25f, 0f, false, false, .407f, .195f)
                lineToRelative(2.28f, -1.834f)
                arcToRelative(.5f, .5f, 0f, false, true, .627f, 0f)
                lineToRelative(2.28f, 1.834f)
                arcTo(.25f, .25f, 0f, false, false, 16f, 9.751f)
                verticalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 19.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -5f)
                horizontalLineTo(20f)
            }
}

public val LucideIcons.All.BookBookmarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BookBookmark: ImageVector
    @Composable get() = BookBookmarkDefinition.asImageVector()


@Deprecated("Renamed to BookBookmark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BookBookmarkDefinition", "io.github.thelacspace.lucide.all.BookBookmarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BookMarkedDefinition: LucideIconDefinition
    get() = BookBookmarkDefinition

@Deprecated("Renamed to BookBookmark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BookBookmark", "io.github.thelacspace.lucide.all.BookBookmark"), DeprecationLevel.WARNING)
public val LucideIcons.All.BookMarked: ImageVector
    @Composable get() = BookBookmark
