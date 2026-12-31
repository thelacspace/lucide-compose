package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LinkBroken") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 6f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(5f, 5f, 0f, false, true, 8.415f, 3.51f)
                arcTo(5f, 5f, 0f, false, true, 19.5f, 11.5f)
                lineTo(18f, 13f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13f, 18f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(5f, 5f, 0f, false, true, -8.415f, -3.51f)
                arcTo(5f, 5f, 0f, false, true, 4.5f, 12.5f)
                lineTo(6f, 11f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 20f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 7f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 17f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 2f)
                verticalLineToRelative(2f)
            }
}

public val LucideIcons.All.LinkBrokenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LinkBroken: ImageVector
    @Composable get() = LinkBrokenDefinition.asImageVector()


@Deprecated("Renamed to LinkBroken. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LinkBrokenDefinition", "io.github.thelacspace.lucide.all.LinkBrokenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnlinkDefinition: LucideIconDefinition
    get() = LinkBrokenDefinition

@Deprecated("Renamed to LinkBroken. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LinkBroken", "io.github.thelacspace.lucide.all.LinkBroken"), DeprecationLevel.WARNING)
public val LucideIcons.All.Unlink: ImageVector
    @Composable get() = LinkBroken
