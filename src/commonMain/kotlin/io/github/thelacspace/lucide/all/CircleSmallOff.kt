package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleSmallOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.666f, 6.01f)
                arcTo(6f, 6f, 0f, false, true, 18f, 12f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.243f, 16.243f)
                arcToRelative(6f, 6f, 0f, false, true, -8.486f, -8.486f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
}

public val LucideIcons.All.CircleSmallOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleSmallOff: ImageVector
    @Composable get() = CircleSmallOffDefinition.asImageVector()
