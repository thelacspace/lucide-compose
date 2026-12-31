package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TrashRotateCcw") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 12f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 20f)
                arcToRelative(5f, 5f, 0f, false, false, 9f, -3f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                arcToRelative(4.82f, 4.82f, 0f, false, false, -3.41f, 1.41f)
                lineTo(11f, 16f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 6f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 6f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 6f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(1.5f)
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

public val LucideIcons.All.TrashRotateCcwDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TrashRotateCcw: ImageVector
    @Composable get() = TrashRotateCcwDefinition.asImageVector()
