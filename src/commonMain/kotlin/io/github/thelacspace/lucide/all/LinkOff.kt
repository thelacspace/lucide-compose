package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LinkOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.328f, 5.672f)
                lineTo(12.5f, 4.5f)
                arcToRelative(5f, 5f, 0f, false, true, 8.415f, 3.51f)
                arcTo(5f, 5f, 0f, false, true, 19.5f, 11.5f)
                lineToRelative(-1.172f, 1.172f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13f, 18f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(5f, 5f, 0f, false, true, -8.415f, -3.51f)
                arcTo(5f, 5f, 0f, false, true, 4.5f, 12.5f)
                lineTo(6f, 11f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.828f, 9.172f)
                lineTo(15f, 9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 15f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.LinkOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LinkOff: ImageVector
    @Composable get() = LinkOffDefinition.asImageVector()
