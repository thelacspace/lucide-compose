package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartRadar") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 18f)
                lineToRelative(3.085f, -8.125f)
                lineTo(12f, 4.103f)
                lineTo(3.473f, 9.442f)
                lineToRelative(3.196f, 10.554f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 9f)
                lineToRelative(10f, 3f)
                lineToRelative(6f, 9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 21f)
                lineToRelative(6f, -9f)
                lineToRelative(10f, -3f)
            }
}

public val LucideIcons.All.ChartRadarDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartRadar: ImageVector
    @Composable get() = ChartRadarDefinition.asImageVector()
