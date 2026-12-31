package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Send") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10.03f, 15.76f)
                arcToRelative(3f, 3f, 0f, false, false, -1.8f, -1.8f)
                lineToRelative(-5.71f, -2.08f)
                arcToRelative(1f, 1f, 0f, false, true, .1f, -1.8f)
                lineToRelative(17f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, 1.3f)
                lineToRelative(-7f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, -.04f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(20.7f, 3.3f)
                lineTo(9.34f, 14.66f)
            }
}

public val LucideIcons.All.SendDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Send: ImageVector
    @Composable get() = SendDefinition.asImageVector()
