package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelLeftOpen") { strokeWidth ->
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
                moveToRelative(14f, 9f)
                lineToRelative(3f, 3f)
                lineToRelative(-3f, 3f)
            }
}

public val LucideIcons.All.PanelLeftOpenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelLeftOpen: ImageVector
    @Composable get() = PanelLeftOpenDefinition.asImageVector()


@Deprecated("Renamed to PanelLeftOpen", ReplaceWith("PanelLeftOpenDefinition", "io.github.thelacspace.lucide.all.PanelLeftOpenDefinition"))
public val LucideIcons.All.SidebarOpenDefinition: LucideIconDefinition
    get() = PanelLeftOpenDefinition

@Deprecated("Renamed to PanelLeftOpen", ReplaceWith("PanelLeftOpen", "io.github.thelacspace.lucide.all.PanelLeftOpen"))
public val LucideIcons.All.SidebarOpen: ImageVector
    @Composable get() = PanelLeftOpen
