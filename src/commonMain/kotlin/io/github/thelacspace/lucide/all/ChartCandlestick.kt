package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartCandlestick") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9f, 5f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 9.0f)
                horizontalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 15f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 3f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 5.0f)
                horizontalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 13f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
}

public val LucideIcons.All.ChartCandlestickDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartCandlestick: ImageVector
    @Composable get() = ChartCandlestickDefinition.asImageVector()


@Deprecated("Renamed to ChartCandlestick. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartCandlestickDefinition", "io.github.thelacspace.lucide.all.ChartCandlestickDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CandlestickChartDefinition: LucideIconDefinition
    get() = ChartCandlestickDefinition

@Deprecated("Renamed to ChartCandlestick. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ChartCandlestick", "io.github.thelacspace.lucide.all.ChartCandlestick"), DeprecationLevel.WARNING)
public val LucideIcons.All.CandlestickChart: ImageVector
    @Composable get() = ChartCandlestick
