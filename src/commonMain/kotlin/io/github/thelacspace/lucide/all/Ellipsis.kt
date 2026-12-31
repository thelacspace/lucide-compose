package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Ellipsis") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.0f, 12.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.0f, 12.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 12.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.EllipsisDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Ellipsis: ImageVector
    @Composable get() = EllipsisDefinition.asImageVector()


@Deprecated("Renamed to Ellipsis. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EllipsisDefinition", "io.github.thelacspace.lucide.all.EllipsisDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MoreHorizontalDefinition: LucideIconDefinition
    get() = EllipsisDefinition

@Deprecated("Renamed to Ellipsis. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Ellipsis", "io.github.thelacspace.lucide.all.Ellipsis"), DeprecationLevel.WARNING)
public val LucideIcons.All.MoreHorizontal: ImageVector
    @Composable get() = Ellipsis
