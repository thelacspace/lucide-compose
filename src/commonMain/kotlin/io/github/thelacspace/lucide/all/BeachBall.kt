package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BeachBall") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.07f, 4.93f)
                arcTo(10f, 4f, 135f, false, false, 4.93f, 19.07f)
                arcTo(10f, 4f, 135f, false, false, 19.07f, 4.93f)
            }
}

public val LucideIcons.All.BeachBallDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BeachBall: ImageVector
    @Composable get() = BeachBallDefinition.asImageVector()
