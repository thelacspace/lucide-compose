package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CaretsToAxisDashedHorizontal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 12f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 12f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 12f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.298f, 20.288f)
                arcTo(1f, 1f, 0f, false, false, 8f, 22f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, .703f, -1.712f)
                lineToRelative(-3.991f, -3.99f)
                arcToRelative(1f, 1f, 0f, false, false, -1.424f, -.001f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7.298f, 3.712f)
                arcTo(1f, 1f, 0f, false, true, 8f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, .703f, 1.712f)
                lineToRelative(-3.991f, 3.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1.424f, .001f)
                close()
            }
}

public val LucideIcons.All.CaretsToAxisDashedHorizontalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CaretsToAxisDashedHorizontal: ImageVector
    @Composable get() = CaretsToAxisDashedHorizontalDefinition.asImageVector()


@Deprecated("Renamed to CaretsToAxisDashedHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CaretsToAxisDashedHorizontalDefinition", "io.github.thelacspace.lucide.all.CaretsToAxisDashedHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.FlipHorizontal2Definition: LucideIconDefinition
    get() = CaretsToAxisDashedHorizontalDefinition

@Deprecated("Renamed to CaretsToAxisDashedHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CaretsToAxisDashedHorizontal", "io.github.thelacspace.lucide.all.CaretsToAxisDashedHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.FlipHorizontal2: ImageVector
    @Composable get() = CaretsToAxisDashedHorizontal


@Deprecated("Renamed to CaretsToAxisDashedHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CaretsToAxisDashedHorizontalDefinition", "io.github.thelacspace.lucide.all.CaretsToAxisDashedHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.TrianglesCenterlineDashedHorizontalDefinition: LucideIconDefinition
    get() = CaretsToAxisDashedHorizontalDefinition

@Deprecated("Renamed to CaretsToAxisDashedHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CaretsToAxisDashedHorizontal", "io.github.thelacspace.lucide.all.CaretsToAxisDashedHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.TrianglesCenterlineDashedHorizontal: ImageVector
    @Composable get() = CaretsToAxisDashedHorizontal
