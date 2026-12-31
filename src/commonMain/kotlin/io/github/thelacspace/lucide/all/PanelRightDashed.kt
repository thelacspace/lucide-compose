package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelRightDashed") { strokeWidth ->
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
                moveTo(15f, 14f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 19f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 3f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 9f)
                verticalLineToRelative(1f)
            }
}

public val LucideIcons.All.PanelRightDashedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelRightDashed: ImageVector
    @Composable get() = PanelRightDashedDefinition.asImageVector()


@Deprecated("Renamed to PanelRightDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelRightDashedDefinition", "io.github.thelacspace.lucide.all.PanelRightDashedDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelRightInactiveDefinition: LucideIconDefinition
    get() = PanelRightDashedDefinition

@Deprecated("Renamed to PanelRightDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelRightDashed", "io.github.thelacspace.lucide.all.PanelRightDashed"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelRightInactive: ImageVector
    @Composable get() = PanelRightDashed
