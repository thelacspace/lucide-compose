package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LinkInterlocked") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 13f)
                arcToRelative(5f, 5f, 0f, false, false, 7.54f, .54f)
                lineToRelative(2f, -2f)
                arcToRelative(5f, 5f, 0f, false, false, -7.07f, -7.07f)
                lineToRelative(-.72f, .71f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 11f)
                arcToRelative(5f, 5f, 0f, false, false, -7.54f, -.54f)
                lineToRelative(-2f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, 7.07f, 7.07f)
                lineToRelative(.71f, -.71f)
            }
}

public val LucideIcons.All.LinkInterlockedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LinkInterlocked: ImageVector
    @Composable get() = LinkInterlockedDefinition.asImageVector()
