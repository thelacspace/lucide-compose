package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CirclesSmall") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.563f, 18.896f)
                arcToRelative(6f, 6f, 0f, true, true, -8.459f, -8.459f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 9.0f)
                arcToRelative(6.0f, 6.0f, 0f, true, false, 12.0f, 0f)
                arcToRelative(6.0f, 6.0f, 0f, true, false, -12.0f, 0f)
            }
}

public val LucideIcons.All.CirclesSmallDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CirclesSmall: ImageVector
    @Composable get() = CirclesSmallDefinition.asImageVector()
