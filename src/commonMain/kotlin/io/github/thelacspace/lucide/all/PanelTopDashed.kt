package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelTopDashed") { strokeWidth ->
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
                moveTo(14f, 9f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 9f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 9f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 9f)
                horizontalLineToRelative(1f)
            }
}

public val LucideIcons.All.PanelTopDashedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelTopDashed: ImageVector
    @Composable get() = PanelTopDashedDefinition.asImageVector()


@Deprecated("Renamed to PanelTopDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelTopDashedDefinition", "io.github.thelacspace.lucide.all.PanelTopDashedDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelTopInactiveDefinition: LucideIconDefinition
    get() = PanelTopDashedDefinition

@Deprecated("Renamed to PanelTopDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelTopDashed", "io.github.thelacspace.lucide.all.PanelTopDashed"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelTopInactive: ImageVector
    @Composable get() = PanelTopDashed
