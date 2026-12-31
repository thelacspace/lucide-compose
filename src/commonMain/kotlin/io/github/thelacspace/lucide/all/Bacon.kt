package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Bacon") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.795f, 16.804f)
                curveToRelative(-.789f, -.79f, -1.09f, -2.018f, -.442f, -2.928f)
                curveToRelative(1.933f, -2.713f, 4.414f, -1.05f, 6.145f, -5.378f)
                curveToRelative(1.868f, -4.67f, 4.608f, -2.366f, 6.592f, -6.107f)
                curveToRelative(.218f, -.412f, .78f, -.53f, 1.11f, -.2f)
                lineToRelative(5.005f, 5.005f)
                curveToRelative(.789f, .79f, 1.09f, 2.018f, .442f, 2.928f)
                curveToRelative(-1.933f, 2.713f, -4.414f, 1.05f, -6.145f, 5.378f)
                curveToRelative(-1.868f, 4.67f, -4.608f, 2.366f, -6.591f, 6.107f)
                curveToRelative(-.22f, .412f, -.78f, .53f, -1.11f, .2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(4.5f, 18.5f)
                curveToRelative(2f, -5f, 5f, -2f, 7f, -7f)
                reflectiveCurveToRelative(5f, -2f, 7f, -7f)
            }
}

public val LucideIcons.All.BaconDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Bacon: ImageVector
    @Composable get() = BaconDefinition.asImageVector()
