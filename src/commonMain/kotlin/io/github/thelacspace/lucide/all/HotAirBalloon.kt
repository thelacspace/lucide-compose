package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HotAirBalloon") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.5f, 18f)
                curveTo(10f, 15f, 9f, 12f, 9f, 9f)
                arcToRelative(3f, 7f, 0f, false, true, 6f, 0f)
                curveToRelative(0f, 3f, -1f, 6f, -2.5f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 18f)
                curveToRelative(3f, -3f, 5f, -5f, 5f, -9f)
                arcTo(8f, 7f, 0f, false, false, 4f, 9f)
                curveToRelative(0f, 4f, 2f, 6f, 5f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 18f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
}

public val LucideIcons.All.HotAirBalloonDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HotAirBalloon: ImageVector
    @Composable get() = HotAirBalloonDefinition.asImageVector()
