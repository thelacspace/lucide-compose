package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ArrowsFromAxisDashedVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 10f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 4f)
                verticalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(19f, 15f)
                lineToRelative(3f, -3f)
                lineToRelative(-3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5f, 15f)
                lineToRelative(-3f, -3f)
                lineToRelative(3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 12f)
                horizontalLineTo(2f)
            }
}

public val LucideIcons.All.ArrowsFromAxisDashedVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ArrowsFromAxisDashedVertical: ImageVector
    @Composable get() = ArrowsFromAxisDashedVerticalDefinition.asImageVector()


@Deprecated("Renamed to ArrowsFromAxisDashedVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowsFromAxisDashedVerticalDefinition", "io.github.thelacspace.lucide.all.ArrowsFromAxisDashedVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnfoldHorizontalDefinition: LucideIconDefinition
    get() = ArrowsFromAxisDashedVerticalDefinition

@Deprecated("Renamed to ArrowsFromAxisDashedVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowsFromAxisDashedVertical", "io.github.thelacspace.lucide.all.ArrowsFromAxisDashedVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnfoldHorizontal: ImageVector
    @Composable get() = ArrowsFromAxisDashedVertical
