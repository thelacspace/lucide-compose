package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MailPen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15.363f, 17.634f)
                arcToRelative(2f, 2f, 0f, false, false, -.506f, .854f)
                lineToRelative(-.837f, 2.87f)
                arcToRelative(.5f, .5f, 0f, false, false, .62f, .62f)
                lineToRelative(2.87f, -.837f)
                arcToRelative(2f, 2f, 0f, false, false, .854f, -.506f)
                lineToRelative(3.013f, -3.009f)
                arcToRelative(1f, 1f, 0f, true, false, -3.004f, -3.004f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 10.38f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6.25f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 7f)
                lineToRelative(-8.991f, 5.727f)
                arcToRelative(2f, 2f, 0f, false, true, -2.009f, 0f)
                lineTo(2f, 7f)
            }
}

public val LucideIcons.All.MailPenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MailPen: ImageVector
    @Composable get() = MailPenDefinition.asImageVector()
