package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BookOpenCheck") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 5f)
                verticalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 12f)
                lineToRelative(2f, 2f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 6f)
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
                horizontalLineToRelative(4.001f)
                arcTo(2f, 2f, 0f, false, false, 22f, 17f)
                verticalLineToRelative(-1.344f)
            }
}

public val LucideIcons.All.BookOpenCheckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BookOpenCheck: ImageVector
    @Composable get() = BookOpenCheckDefinition.asImageVector()
