package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Jacket") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                curveToRelative(0f, 2.6f, 4f, 4.4f, 4f, 7f)
                curveToRelative(0f, -2.6f, 4f, -4.4f, 4f, -7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 10f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 17f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 20f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                horizontalLineTo(9f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, 7f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 17f)
                horizontalLineToRelative(2f)
            }
}

public val LucideIcons.All.JacketDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Jacket: ImageVector
    @Composable get() = JacketDefinition.asImageVector()
