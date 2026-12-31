package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("NavigationVerticalOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10.26f, 4.6f)
                lineToRelative(.81f, -1.98f)
                arcToRelative(1f, 1f, 0f, false, true, 1.86f, 0f)
                lineToRelative(3.25f, 7.9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 19.97f)
                arcToRelative(1f, 1f, 0f, false, true, -1.43f, .93f)
                lineToRelative(-5.28f, -2.5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.58f, 0f)
                lineToRelative(-5.28f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.36f, -1.28f)
                lineTo(8.61f, 8.61f)
            }
}

public val LucideIcons.All.NavigationVerticalOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.NavigationVerticalOff: ImageVector
    @Composable get() = NavigationVerticalOffDefinition.asImageVector()


@Deprecated("Renamed to NavigationVerticalOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("NavigationVerticalOffDefinition", "io.github.thelacspace.lucide.all.NavigationVerticalOffDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Navigation2OffDefinition: LucideIconDefinition
    get() = NavigationVerticalOffDefinition

@Deprecated("Renamed to NavigationVerticalOff. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("NavigationVerticalOff", "io.github.thelacspace.lucide.all.NavigationVerticalOff"), DeprecationLevel.WARNING)
public val LucideIcons.All.Navigation2Off: ImageVector
    @Composable get() = NavigationVerticalOff
