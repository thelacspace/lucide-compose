package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Link") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 6f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(5f, 5f, 0f, false, true, 8.415f, 3.51f)
                arcTo(5f, 5f, 0f, false, true, 19.5f, 11.5f)
                lineTo(18f, 13f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13f, 18f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(5f, 5f, 0f, false, true, -8.415f, -3.51f)
                arcTo(5f, 5f, 0f, false, true, 4.5f, 12.5f)
                lineTo(6f, 11f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 15f)
                lineToRelative(6f, -6f)
            }
}

public val LucideIcons.All.LinkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Link: ImageVector
    @Composable get() = LinkDefinition.asImageVector()
