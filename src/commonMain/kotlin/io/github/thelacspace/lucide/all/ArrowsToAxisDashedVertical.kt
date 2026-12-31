package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ArrowsToAxisDashedVertical") { strokeWidth ->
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
                moveTo(16f, 12f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(19f, 15f)
                lineToRelative(-3f, -3f)
                lineToRelative(3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5f, 15f)
                lineToRelative(3f, -3f)
                lineToRelative(-3f, -3f)
            }
}

public val LucideIcons.All.ArrowsToAxisDashedVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ArrowsToAxisDashedVertical: ImageVector
    @Composable get() = ArrowsToAxisDashedVerticalDefinition.asImageVector()


@Deprecated("Renamed to ArrowsToAxisDashedVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowsToAxisDashedVerticalDefinition", "io.github.thelacspace.lucide.all.ArrowsToAxisDashedVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.FoldHorizontalDefinition: LucideIconDefinition
    get() = ArrowsToAxisDashedVerticalDefinition

@Deprecated("Renamed to ArrowsToAxisDashedVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowsToAxisDashedVertical", "io.github.thelacspace.lucide.all.ArrowsToAxisDashedVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.FoldHorizontal: ImageVector
    @Composable get() = ArrowsToAxisDashedVertical
