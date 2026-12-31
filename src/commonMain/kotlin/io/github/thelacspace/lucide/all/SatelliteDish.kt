package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SatelliteDish") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(18f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.824f, 10.459f)
                arcToRelative(8f, 8f, 0f, false, false, 10.717f, 10.717f)
                curveToRelative(.558f, -.276f, .623f, -1.012f, .183f, -1.452f)
                lineToRelative(-9.448f, -9.448f)
                curveToRelative(-.44f, -.44f, -1.176f, -.375f, -1.452f, .183f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                arcTo(10f, 10f, 0f, false, false, 12f, 2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 15f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.SatelliteDishDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SatelliteDish: ImageVector
    @Composable get() = SatelliteDishDefinition.asImageVector()
