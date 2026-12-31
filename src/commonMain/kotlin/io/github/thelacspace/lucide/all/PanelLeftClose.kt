package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelLeftClose") { strokeWidth ->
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
            lucidePath(strokeWidth) {
                moveToRelative(16f, 15f)
                lineToRelative(-3f, -3f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.PanelLeftCloseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelLeftClose: ImageVector
    @Composable get() = PanelLeftCloseDefinition.asImageVector()


@Deprecated("Renamed to PanelLeftClose. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelLeftCloseDefinition", "io.github.thelacspace.lucide.all.PanelLeftCloseDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SidebarCloseDefinition: LucideIconDefinition
    get() = PanelLeftCloseDefinition

@Deprecated("Renamed to PanelLeftClose. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelLeftClose", "io.github.thelacspace.lucide.all.PanelLeftClose"), DeprecationLevel.WARNING)
public val LucideIcons.All.SidebarClose: ImageVector
    @Composable get() = PanelLeftClose
