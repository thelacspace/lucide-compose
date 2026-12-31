package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartLine") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(19f, 9f)
                lineToRelative(-5f, 5f)
                lineToRelative(-4f, -4f)
                lineToRelative(-3f, 3f)
            }
}

public val LucideIcons.All.ChartLineDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartLine: ImageVector
    @Composable get() = ChartLineDefinition.asImageVector()


@Deprecated("Renamed to ChartLine. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartLineDefinition", "io.github.thelacspace.lucide.all.ChartLineDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.LineChartDefinition: LucideIconDefinition
    get() = ChartLineDefinition

@Deprecated("Renamed to ChartLine. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartLine", "io.github.thelacspace.lucide.all.ChartLine"), DeprecationLevel.WARNING)
public val LucideIcons.All.LineChart: ImageVector
    @Composable get() = ChartLine
