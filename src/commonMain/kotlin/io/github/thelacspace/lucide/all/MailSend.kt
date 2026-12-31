package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MailSend") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21.317f, 14.035f)
                arcToRelative(.5f, .5f, 0f, false, true, .649f, .647f)
                lineToRelative(-2.75f, 7f)
                arcToRelative(.5f, .5f, 0f, false, true, -.928f, .01f)
                lineToRelative(-1.012f, -2.428f)
                arcToRelative(1f, 1f, 0f, false, false, -.54f, -.54f)
                lineToRelative(-2.427f, -1.008f)
                arcToRelative(.5f, .5f, 0f, false, true, .008f, -.927f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 10f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6.93f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 7f)
                lineToRelative(-8.97f, 5.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.06f, 0f)
                lineTo(2f, 7f)
            }
}

public val LucideIcons.All.MailSendDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MailSend: ImageVector
    @Composable get() = MailSendDefinition.asImageVector()
