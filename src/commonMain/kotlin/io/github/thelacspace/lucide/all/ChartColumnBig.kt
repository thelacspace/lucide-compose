package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartColumnBig") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 5.0f)
                horizontalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(10.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-10.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 8.0f)
                horizontalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(7.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-7.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.ChartColumnBigDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartColumnBig: ImageVector
    @Composable get() = ChartColumnBigDefinition.asImageVector()


@Deprecated("Renamed to ChartColumnBig. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartColumnBigDefinition", "io.github.thelacspace.lucide.all.ChartColumnBigDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChartBigDefinition: LucideIconDefinition
    get() = ChartColumnBigDefinition

@Deprecated("Renamed to ChartColumnBig. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartColumnBig", "io.github.thelacspace.lucide.all.ChartColumnBig"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChartBig: ImageVector
    @Composable get() = ChartColumnBig
