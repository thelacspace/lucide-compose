package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ListXCorner") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(15f, 16f)
                lineToRelative(5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 12f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 5f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 16f)
                lineToRelative(-5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 19f)
                horizontalLineToRelative(8.5f)
            }
}

public val LucideIcons.All.ListXCornerDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ListXCorner: ImageVector
    @Composable get() = ListXCornerDefinition.asImageVector()
