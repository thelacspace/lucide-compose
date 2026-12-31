package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Cap") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.04f, 4.017f)
                arcToRelative(12f, 12f, 0f, false, false, -2.631f, 11.101f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 16f)
                curveToRelative(3.298f, 0f, 6f, -3f, 10f, -3f)
                arcToRelative(8f, 8f, 0f, false, true, 6.81f, 3.799f)
                arcToRelative(1.33f, 1.33f, 0f, false, true, .19f, .701f)
                arcToRelative(.5f, .5f, 0f, false, true, -.5f, .5f)
                curveToRelative(-.732f, .001f, -2.04f, -1.004f, -3.5f, -1f)
                curveToRelative(-3.005f, .008f, -5.197f, 2.982f, -8f, 3f)
                curveToRelative(-2.761f, 0f, -5f, -1.79f, -5f, -4f)
                curveToRelative(-1.5f, 0f, -2.543f, -.664f, -2.713f, -1.3f)
                arcTo(8.5f, 8.5f, 0f, true, true, 19f, 12.5f)
                arcToRelative(8.6f, 8.6f, 0f, false, true, -.131f, 1.496f)
            }
}

public val LucideIcons.All.CapDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Cap: ImageVector
    @Composable get() = CapDefinition.asImageVector()
