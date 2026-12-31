package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelLeft") { strokeWidth ->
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
            lucidePath(strokeWidth) {
                moveTo(9f, 3f)
                verticalLineToRelative(18f)
            }
}

public val LucideIcons.All.PanelLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelLeft: ImageVector
    @Composable get() = PanelLeftDefinition.asImageVector()


@Deprecated("Renamed to PanelLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelLeftDefinition", "io.github.thelacspace.lucide.all.PanelLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SidebarDefinition: LucideIconDefinition
    get() = PanelLeftDefinition

@Deprecated("Renamed to PanelLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelLeft", "io.github.thelacspace.lucide.all.PanelLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.Sidebar: ImageVector
    @Composable get() = PanelLeft
