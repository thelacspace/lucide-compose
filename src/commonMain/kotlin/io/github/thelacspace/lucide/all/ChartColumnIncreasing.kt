package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartColumnIncreasing") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 17f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 17f)
                verticalLineTo(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 17f)
                verticalLineToRelative(-3f)
            }
}

public val LucideIcons.All.ChartColumnIncreasingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartColumnIncreasing: ImageVector
    @Composable get() = ChartColumnIncreasingDefinition.asImageVector()


@Deprecated("Renamed to ChartColumnIncreasing. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartColumnIncreasingDefinition", "io.github.thelacspace.lucide.all.ChartColumnIncreasingDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChart4Definition: LucideIconDefinition
    get() = ChartColumnIncreasingDefinition

@Deprecated("Renamed to ChartColumnIncreasing. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartColumnIncreasing", "io.github.thelacspace.lucide.all.ChartColumnIncreasing"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChart4: ImageVector
    @Composable get() = ChartColumnIncreasing
