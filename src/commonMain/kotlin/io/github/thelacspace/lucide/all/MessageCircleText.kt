package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MessageCircleText") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3.086f, 17.509f)
                arcToRelative(2f, 2f, 0f, false, false, -.094f, -1.167f)
                arcToRelative(10f, 10f, 0f, true, true, 4.777f, 4.719f)
                arcToRelative(2f, 2f, 0f, false, false, -1.099f, -.092f)
                lineToRelative(-3.413f, .998f)
                arcToRelative(1f, 1f, 0f, false, true, -1.236f, -1.168f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 12f)
                horizontalLineToRelative(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 16f)
                horizontalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 8f)
                horizontalLineToRelative(7f)
            }
}

public val LucideIcons.All.MessageCircleTextDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MessageCircleText: ImageVector
    @Composable get() = MessageCircleTextDefinition.asImageVector()
