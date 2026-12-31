package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartBarBig") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 13.0f)
                horizontalLineToRelative(7.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-7.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 5.0f)
                horizontalLineToRelative(10.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-10.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.ChartBarBigDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartBarBig: ImageVector
    @Composable get() = ChartBarBigDefinition.asImageVector()


@Deprecated("Renamed to ChartBarBig. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartBarBigDefinition", "io.github.thelacspace.lucide.all.ChartBarBigDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChartHorizontalBigDefinition: LucideIconDefinition
    get() = ChartBarBigDefinition

@Deprecated("Renamed to ChartBarBig. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartBarBig", "io.github.thelacspace.lucide.all.ChartBarBig"), DeprecationLevel.WARNING)
public val LucideIcons.All.BarChartHorizontalBig: ImageVector
    @Composable get() = ChartBarBig
