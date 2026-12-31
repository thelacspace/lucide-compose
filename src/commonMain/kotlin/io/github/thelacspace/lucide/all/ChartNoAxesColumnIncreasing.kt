package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartNoAxesColumnIncreasing") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5f, 21f)
                verticalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 21f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 21f)
                verticalLineTo(3f)
            }
}

public val LucideIcons.All.ChartNoAxesColumnIncreasingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartNoAxesColumnIncreasing: ImageVector
    @Composable get() = ChartNoAxesColumnIncreasingDefinition.asImageVector()


@Deprecated("Renamed to ChartNoAxesColumnIncreasing. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartNoAxesColumnIncreasingDefinition", "io.github.thelacspace.lucide.all.ChartNoAxesColumnIncreasingDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChartDefinition: LucideIconDefinition
    get() = ChartNoAxesColumnIncreasingDefinition

@Deprecated("Renamed to ChartNoAxesColumnIncreasing. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartNoAxesColumnIncreasing", "io.github.thelacspace.lucide.all.ChartNoAxesColumnIncreasing"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChart: ImageVector
    @Composable get() = ChartNoAxesColumnIncreasing
