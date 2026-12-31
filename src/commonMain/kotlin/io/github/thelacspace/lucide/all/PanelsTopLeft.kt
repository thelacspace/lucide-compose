package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelsTopLeft") { strokeWidth ->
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
                moveTo(3f, 9f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 21f)
                verticalLineTo(9f)
            }
}

public val LucideIcons.All.PanelsTopLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelsTopLeft: ImageVector
    @Composable get() = PanelsTopLeftDefinition.asImageVector()


@Deprecated("Renamed to PanelsTopLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelsTopLeftDefinition", "io.github.thelacspace.lucide.all.PanelsTopLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.LayoutDefinition: LucideIconDefinition
    get() = PanelsTopLeftDefinition

@Deprecated("Renamed to PanelsTopLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelsTopLeft", "io.github.thelacspace.lucide.all.PanelsTopLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.Layout: ImageVector
    @Composable get() = PanelsTopLeft
