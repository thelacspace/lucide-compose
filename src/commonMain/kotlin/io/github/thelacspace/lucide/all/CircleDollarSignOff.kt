package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleDollarSignOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 18f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 6.344f)
                verticalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.414f, 15.414f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 8f)
                horizontalLineToRelative(-2.344f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.071f, 19.071f)
                arcTo(1f, 1f, 0f, false, true, 4.93f, 4.93f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.357f, 2.687f)
                arcToRelative(10f, 10f, 0f, false, true, 12.956f, 12.956f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.586f, 8.586f)
                arcTo(2f, 2f, 0f, false, false, 10f, 12f)
                horizontalLineToRelative(2f)
            }
}

public val LucideIcons.All.CircleDollarSignOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleDollarSignOff: ImageVector
    @Composable get() = CircleDollarSignOffDefinition.asImageVector()
