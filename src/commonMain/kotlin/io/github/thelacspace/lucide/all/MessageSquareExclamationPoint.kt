package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MessageSquareExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(22f, 17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6.828f)
                arcToRelative(2f, 2f, 0f, false, false, -1.414f, .586f)
                lineToRelative(-2.202f, 2.202f)
                arcTo(.71f, .71f, 0f, false, true, 2f, 21.286f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 15f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                verticalLineToRelative(4f)
            }
}

public val LucideIcons.All.MessageSquareExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MessageSquareExclamationPoint: ImageVector
    @Composable get() = MessageSquareExclamationPointDefinition.asImageVector()


@Deprecated("Renamed to MessageSquareExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageSquareExclamationPointDefinition", "io.github.thelacspace.lucide.all.MessageSquareExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageSquareAlertDefinition: LucideIconDefinition
    get() = MessageSquareExclamationPointDefinition

@Deprecated("Renamed to MessageSquareExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageSquareExclamationPoint", "io.github.thelacspace.lucide.all.MessageSquareExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageSquareAlert: ImageVector
    @Composable get() = MessageSquareExclamationPoint


@Deprecated("Renamed to MessageSquareExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageSquareExclamationPointDefinition", "io.github.thelacspace.lucide.all.MessageSquareExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageSquareWarningDefinition: LucideIconDefinition
    get() = MessageSquareExclamationPointDefinition

@Deprecated("Renamed to MessageSquareExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MessageSquareExclamationPoint", "io.github.thelacspace.lucide.all.MessageSquareExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.MessageSquareWarning: ImageVector
    @Composable get() = MessageSquareExclamationPoint
