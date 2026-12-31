package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BookOpenText") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 5f)
                verticalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 13f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 9f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.001f, 19f)
                arcTo(2f, 2f, 0f, false, false, 22f, 17f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.999f, -2f)
                lineTo(16f, 3.002f)
                arcTo(5f, 5f, 0f, false, false, 12f, 5f)
                arcToRelative(5f, 5f, 0f, false, false, -4f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.999f, 2f)
                horizontalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, true, 4f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 4f, -2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 9f)
                horizontalLineToRelative(2f)
            }
}

public val LucideIcons.All.BookOpenTextDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BookOpenText: ImageVector
    @Composable get() = BookOpenTextDefinition.asImageVector()
