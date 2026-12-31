package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BigWave") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 14f)
                curveToRelative(.6f, .5f, 1.2f, 1f, 2.5f, 1f)
                curveToRelative(.633f, 0f, 1.106f, -.128f, 1.5f, -.32f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 20f)
                curveToRelative(.6f, .5f, 1.2f, 1f, 2.5f, 1f)
                curveToRelative(2.5f, 0f, 2.5f, -2f, 5f, -2f)
                curveToRelative(2.6f, 0f, 2.4f, 2f, 5f, 2f)
                curveToRelative(2.5f, 0f, 2.5f, -2f, 5f, -2f)
                curveToRelative(1.3f, 0f, 1.9f, .5f, 2.5f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 7.383f)
                curveTo(4.583f, 5.313f, 6.397f, 3f, 10f, 3f)
                curveToRelative(1.984f, 0f, 3.63f, 1.083f, 3.946f, 2.504f)
                curveToRelative(.06f, .27f, -.17f, .496f, -.446f, .496f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 9f)
                curveToRelative(3f, 0f, 3f, -2f, 6f, -2f)
                curveToRelative(1.3f, 0f, 1.9f, .5f, 2.5f, 1f)
            }
}

public val LucideIcons.All.BigWaveDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BigWave: ImageVector
    @Composable get() = BigWaveDefinition.asImageVector()
