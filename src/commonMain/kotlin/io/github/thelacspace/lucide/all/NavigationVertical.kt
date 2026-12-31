package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("NavigationVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.43f, 20.9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.36f, -1.28f)
                lineToRelative(7f, -17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.85f, 0f)
                lineToRelative(7f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, -1.35f, 1.28f)
                lineToRelative(-5.28f, -2.5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.58f, 0f)
                close()
            }
}

public val LucideIcons.All.NavigationVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.NavigationVertical: ImageVector
    @Composable get() = NavigationVerticalDefinition.asImageVector()


@Deprecated("Renamed to NavigationVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("NavigationVerticalDefinition", "io.github.thelacspace.lucide.all.NavigationVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Navigation2Definition: LucideIconDefinition
    get() = NavigationVerticalDefinition

@Deprecated("Renamed to NavigationVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("NavigationVertical", "io.github.thelacspace.lucide.all.NavigationVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.Navigation2: ImageVector
    @Composable get() = NavigationVertical
