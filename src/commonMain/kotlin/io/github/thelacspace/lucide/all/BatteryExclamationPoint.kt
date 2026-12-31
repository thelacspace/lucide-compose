package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BatteryExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 16f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(10f, 8f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 6f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 14f)
                verticalLineToRelative(-4f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 18f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(2f)
            }
}

public val LucideIcons.All.BatteryExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BatteryExclamationPoint: ImageVector
    @Composable get() = BatteryExclamationPointDefinition.asImageVector()


@Deprecated("Renamed to BatteryExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BatteryExclamationPointDefinition", "io.github.thelacspace.lucide.all.BatteryExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BatteryWarningDefinition: LucideIconDefinition
    get() = BatteryExclamationPointDefinition

@Deprecated("Renamed to BatteryExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BatteryExclamationPoint", "io.github.thelacspace.lucide.all.BatteryExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.BatteryWarning: ImageVector
    @Composable get() = BatteryExclamationPoint
