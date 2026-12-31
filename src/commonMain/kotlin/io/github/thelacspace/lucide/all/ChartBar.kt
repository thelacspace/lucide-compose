package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartBar") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 16f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 11f)
                horizontalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 6f)
                horizontalLineToRelative(3f)
            }
}

public val LucideIcons.All.ChartBarDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartBar: ImageVector
    @Composable get() = ChartBarDefinition.asImageVector()


@Deprecated("Renamed to ChartBar", ReplaceWith("ChartBarDefinition", "io.github.thelacspace.lucide.all.ChartBarDefinition"))
public val LucideIcons.All.BarChartHorizontalDefinition: LucideIconDefinition
    get() = ChartBarDefinition

@Deprecated("Renamed to ChartBar", ReplaceWith("ChartBar", "io.github.thelacspace.lucide.all.ChartBar"))
public val LucideIcons.All.BarChartHorizontal: ImageVector
    @Composable get() = ChartBar
