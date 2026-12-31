package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LinkHorizontalBroken") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 7f)
                horizontalLineToRelative(2f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                horizontalLineToRelative(-2f)
                moveToRelative(-6f, 0f)
                horizontalLineTo(7f)
                arcTo(5f, 5f, 0f, false, true, 7f, 7f)
                horizontalLineToRelative(2f)
            }
}

public val LucideIcons.All.LinkHorizontalBrokenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LinkHorizontalBroken: ImageVector
    @Composable get() = LinkHorizontalBrokenDefinition.asImageVector()


@Deprecated("Renamed to LinkHorizontalBroken. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LinkHorizontalBrokenDefinition", "io.github.thelacspace.lucide.all.LinkHorizontalBrokenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Unlink2Definition: LucideIconDefinition
    get() = LinkHorizontalBrokenDefinition

@Deprecated("Renamed to LinkHorizontalBroken. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LinkHorizontalBroken", "io.github.thelacspace.lucide.all.LinkHorizontalBroken"), DeprecationLevel.WARNING)
public val LucideIcons.All.Unlink2: ImageVector
    @Composable get() = LinkHorizontalBroken
