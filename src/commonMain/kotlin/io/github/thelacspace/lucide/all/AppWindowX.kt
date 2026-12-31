package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("AppWindowX") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.5f, 20f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 4f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16.5f, 14.5f)
                lineToRelative(5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 4f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 8f)
                horizontalLineToRelative(20f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21.5f, 14.5f)
                lineToRelative(-5f, 5f)
            }
}

public val LucideIcons.All.AppWindowXDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.AppWindowX: ImageVector
    @Composable get() = AppWindowXDefinition.asImageVector()
