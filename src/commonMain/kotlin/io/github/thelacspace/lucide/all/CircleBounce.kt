package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleBounce") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 13f)
                curveToRelative(2.5f, .5f, 5f, 4f, 5f, 8f)
                curveToRelative(0f, -2.16f, 1.813f, -7.536f, 6f, -11.293f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 6.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.CircleBounceDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleBounce: ImageVector
    @Composable get() = CircleBounceDefinition.asImageVector()
