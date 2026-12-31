package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GraphStar") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12.342f, 9.316f)
                lineToRelative(1.764f, -3.527f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(12.59f, 14.545f)
                lineToRelative(2.35f, 3.759f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.982f, 12.332f)
                lineToRelative(4.03f, .447f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.414f, 17.586f)
                lineTo(8.88f, 14.12f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.025f, 9.742f)
                lineTo(5.317f, 5.505f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 12.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.0f, 4.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 20.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.0f, 13.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 19.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 4.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.GraphStarDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GraphStar: ImageVector
    @Composable get() = GraphStarDefinition.asImageVector()
