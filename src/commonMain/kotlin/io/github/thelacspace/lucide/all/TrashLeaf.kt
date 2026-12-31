package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TrashLeaf") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 11f)
                verticalLineToRelative(3.123f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                curveToRelative(0f, -1.333f, .84f, -2.382f, 2.31f, -2.667f)
                curveToRelative(1.1f, -.213f, 2.236f, -.889f, 2.69f, -1.333f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 11f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 22f)
                arcToRelative(4f, 4f, 0f, false, true, -.847f, -7.91f)
                curveToRelative(2.723f, -.587f, 3.621f, -.885f, 4.568f, -1.996f)
                arcToRelative(.253f, .253f, 0f, false, true, .426f, .053f)
                curveToRelative(.46f, 1.067f, .853f, 2.459f, .853f, 4.353f)
                curveToRelative(0f, 3f, -2.239f, 5.5f, -5f, 5.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 6f)
                verticalLineToRelative(2.483f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 6f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 22f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 6f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
            }
}

public val LucideIcons.All.TrashLeafDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TrashLeaf: ImageVector
    @Composable get() = TrashLeafDefinition.asImageVector()
