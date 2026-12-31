package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MousePointer2") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.97f, 15.76f)
                arcToRelative(3f, 3f, 0f, false, true, 1.8f, -1.8f)
                lineToRelative(5.71f, -2.08f)
                arcToRelative(1f, 1f, 0f, false, false, -.1f, -1.8f)
                lineToRelative(-17f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, 1.3f)
                lineToRelative(7f, 17f)
                arcToRelative(1f, 1f, 0f, false, false, 1.86f, -.04f)
                close()
            }
}

public val LucideIcons.All.MousePointer2Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MousePointer2: ImageVector
    @Composable get() = MousePointer2Definition.asImageVector()
