package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MessagesCircle") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19.95f, 10.05f)
                arcToRelative(7f, 7f, 0f, false, true, 1.412f, 7.872f)
                arcToRelative(1f, 1f, 0f, false, false, -.058f, .787f)
                lineToRelative(.675f, 2.089f)
                arcToRelative(1f, 1f, 0f, false, true, -1.236f, 1.168f)
                lineToRelative(-2.155f, -.631f)
                arcToRelative(1f, 1f, 0f, false, false, -.745f, .06f)
                arcToRelative(7f, 7f, 0f, false, true, -7.793f, -1.445f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.696f, 12.708f)
                arcToRelative(1f, 1f, 0f, false, false, -.058f, -.785f)
                arcToRelative(7f, 7f, 0f, true, true, 3.518f, 3.473f)
                arcToRelative(1f, 1f, 0f, false, false, -.744f, -.061f)
                lineToRelative(-2.155f, .63f)
                arcToRelative(1f, 1f, 0f, false, true, -1.236f, -1.167f)
                close()
            }
}

public val LucideIcons.All.MessagesCircleDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MessagesCircle: ImageVector
    @Composable get() = MessagesCircleDefinition.asImageVector()
