package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BadgeOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19.074f, 19.074f)
                arcToRelative(4f, 4f, 0f, false, true, -3.694f, 1.076f)
                arcToRelative(4f, 4f, 0f, false, true, -6.75f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4.78f, -4.77f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -6.76f)
                arcToRelative(4f, 4f, 0f, false, true, 1.076f, -3.694f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.008f, 3.35f)
                arcToRelative(4f, 4f, 0f, false, true, 6.362f, .5f)
                arcToRelative(4f, 4f, 0f, false, true, 4.78f, 4.78f)
                arcToRelative(4f, 4f, 0f, false, true, .5f, 6.362f)
            }
}

public val LucideIcons.All.BadgeOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BadgeOff: ImageVector
    @Composable get() = BadgeOffDefinition.asImageVector()
