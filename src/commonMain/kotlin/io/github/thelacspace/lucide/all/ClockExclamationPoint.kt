package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ClockExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 6f)
                verticalLineToRelative(6f)
                lineToRelative(4f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 12f)
                verticalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 21f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(21.25f, 8.2f)
                arcTo(10f, 10f, 0f, true, false, 16f, 21.16f)
            }
}

public val LucideIcons.All.ClockExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ClockExclamationPoint: ImageVector
    @Composable get() = ClockExclamationPointDefinition.asImageVector()


@Deprecated("Renamed to ClockExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ClockExclamationPointDefinition", "io.github.thelacspace.lucide.all.ClockExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ClockAlertDefinition: LucideIconDefinition
    get() = ClockExclamationPointDefinition

@Deprecated("Renamed to ClockExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ClockExclamationPoint", "io.github.thelacspace.lucide.all.ClockExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.ClockAlert: ImageVector
    @Composable get() = ClockExclamationPoint
