package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MessageCircleExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.992f, 16.342f)
                arcToRelative(2f, 2f, 0f, false, true, .094f, 1.167f)
                lineToRelative(-1.065f, 3.29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.236f, 1.168f)
                lineToRelative(3.413f, -.998f)
                arcToRelative(2f, 2f, 0f, false, true, 1.099f, .092f)
                arcToRelative(10f, 10f, 0f, true, false, -4.777f, -4.719f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.MessageCircleExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MessageCircleExclamationPoint: ImageVector
    @Composable get() = MessageCircleExclamationPointDefinition.asImageVector()


@Deprecated("Renamed to MessageCircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageCircleExclamationPointDefinition", "io.github.thelacspace.lucide.all.MessageCircleExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageCircleAlertDefinition: LucideIconDefinition
    get() = MessageCircleExclamationPointDefinition

@Deprecated("Renamed to MessageCircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageCircleExclamationPoint", "io.github.thelacspace.lucide.all.MessageCircleExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageCircleAlert: ImageVector
    @Composable get() = MessageCircleExclamationPoint


@Deprecated("Renamed to MessageCircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageCircleExclamationPointDefinition", "io.github.thelacspace.lucide.all.MessageCircleExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageCircleWarningDefinition: LucideIconDefinition
    get() = MessageCircleExclamationPointDefinition

@Deprecated("Renamed to MessageCircleExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageCircleExclamationPoint", "io.github.thelacspace.lucide.all.MessageCircleExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageCircleWarning: ImageVector
    @Composable get() = MessageCircleExclamationPoint
