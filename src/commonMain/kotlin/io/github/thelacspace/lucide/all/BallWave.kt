package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BallWave") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 20f)
                curveToRelative(.6f, .5f, 1.2f, 1f, 2.5f, 1f)
                curveToRelative(2.5f, 0f, 2.5f, -2f, 5f, -2f)
                curveToRelative(2.6f, 0f, 2.4f, 2f, 5f, 2f)
                curveToRelative(2.5f, 0f, 2.5f, -2f, 5f, -2f)
                curveToRelative(1.3f, 0f, 1.9f, .5f, 2.5f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.757f, 13.243f)
                arcToRelative(2f, 6f, 45f, true, false, 8.486f, -8.486f)
                arcToRelative(2f, 6f, 45f, true, false, -8.486f, 8.486f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.0f, 9.0f)
                arcToRelative(6.0f, 6.0f, 0f, true, false, 12.0f, 0f)
                arcToRelative(6.0f, 6.0f, 0f, true, false, -12.0f, 0f)
            }
}

public val LucideIcons.All.BallWaveDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BallWave: ImageVector
    @Composable get() = BallWaveDefinition.asImageVector()
