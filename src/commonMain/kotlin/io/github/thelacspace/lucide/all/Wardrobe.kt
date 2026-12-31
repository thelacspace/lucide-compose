package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Wardrobe") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(14f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 9f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 16f)
                horizontalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 22f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 20f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 9f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.WardrobeDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Wardrobe: ImageVector
    @Composable get() = WardrobeDefinition.asImageVector()
