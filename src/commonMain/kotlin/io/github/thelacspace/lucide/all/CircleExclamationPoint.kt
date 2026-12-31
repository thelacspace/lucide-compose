package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                lineTo(12f, 12f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                lineTo(12.01f, 16f)
            }
}

public val LucideIcons.All.CircleExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleExclamationPoint: ImageVector
    @Composable get() = CircleExclamationPointDefinition.asImageVector()


@Deprecated("Renamed to CircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleExclamationPointDefinition", "io.github.thelacspace.lucide.all.CircleExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlertCircleDefinition: LucideIconDefinition
    get() = CircleExclamationPointDefinition

@Deprecated("Renamed to CircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleExclamationPoint", "io.github.thelacspace.lucide.all.CircleExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlertCircle: ImageVector
    @Composable get() = CircleExclamationPoint


@Deprecated("Renamed to CircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleExclamationPointDefinition", "io.github.thelacspace.lucide.all.CircleExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleAlertDefinition: LucideIconDefinition
    get() = CircleExclamationPointDefinition

@Deprecated("Renamed to CircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleExclamationPoint", "io.github.thelacspace.lucide.all.CircleExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleAlert: ImageVector
    @Composable get() = CircleExclamationPoint
