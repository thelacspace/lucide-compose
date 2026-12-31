package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("EllipsisVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.0f, 12.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.0f, 5.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.0f, 19.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.EllipsisVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.EllipsisVertical: ImageVector
    @Composable get() = EllipsisVerticalDefinition.asImageVector()


@Deprecated("Renamed to EllipsisVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EllipsisVerticalDefinition", "io.github.thelacspace.lucide.all.EllipsisVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MoreVerticalDefinition: LucideIconDefinition
    get() = EllipsisVerticalDefinition

@Deprecated("Renamed to EllipsisVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("EllipsisVertical", "io.github.thelacspace.lucide.all.EllipsisVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.MoreVertical: ImageVector
    @Composable get() = EllipsisVertical
