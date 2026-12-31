package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PanelLeftDashed") { strokeWidth ->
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
                moveTo(9f, 14f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 19f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 3f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 9f)
                verticalLineToRelative(1f)
            }
}

public val LucideIcons.All.PanelLeftDashedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PanelLeftDashed: ImageVector
    @Composable get() = PanelLeftDashedDefinition.asImageVector()


@Deprecated("Renamed to PanelLeftDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelLeftDashedDefinition", "io.github.thelacspace.lucide.all.PanelLeftDashedDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelLeftInactiveDefinition: LucideIconDefinition
    get() = PanelLeftDashedDefinition

@Deprecated("Renamed to PanelLeftDashed. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PanelLeftDashed", "io.github.thelacspace.lucide.all.PanelLeftDashed"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelLeftInactive: ImageVector
    @Composable get() = PanelLeftDashed
