package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelBottomDashed") { strokeWidth ->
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
                moveTo(14f, 15f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 15f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 15f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 15f)
                horizontalLineToRelative(1f)
            }
}

public val LucideIcons.All.PanelBottomDashedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelBottomDashed: ImageVector
    @Composable get() = PanelBottomDashedDefinition.asImageVector()


@Deprecated("Renamed to PanelBottomDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelBottomDashedDefinition", "io.github.thelacspace.lucide.all.PanelBottomDashedDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelBottomInactiveDefinition: LucideIconDefinition
    get() = PanelBottomDashedDefinition

@Deprecated("Renamed to PanelBottomDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelBottomDashed", "io.github.thelacspace.lucide.all.PanelBottomDashed"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelBottomInactive: ImageVector
    @Composable get() = PanelBottomDashed
