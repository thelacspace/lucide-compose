package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ArrowsFromAxisDashedHorizontal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 12f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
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
                moveToRelative(9f, 19f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 5f)
                lineToRelative(3f, -3f)
                lineToRelative(3f, 3f)
            }
}

public val LucideIcons.All.ArrowsFromAxisDashedHorizontalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ArrowsFromAxisDashedHorizontal: ImageVector
    @Composable get() = ArrowsFromAxisDashedHorizontalDefinition.asImageVector()


@Deprecated("Renamed to ArrowsFromAxisDashedHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowsFromAxisDashedHorizontalDefinition", "io.github.thelacspace.lucide.all.ArrowsFromAxisDashedHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnfoldVerticalDefinition: LucideIconDefinition
    get() = ArrowsFromAxisDashedHorizontalDefinition

@Deprecated("Renamed to ArrowsFromAxisDashedHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowsFromAxisDashedHorizontal", "io.github.thelacspace.lucide.all.ArrowsFromAxisDashedHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnfoldVertical: ImageVector
    @Composable get() = ArrowsFromAxisDashedHorizontal
