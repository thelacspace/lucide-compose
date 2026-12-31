package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Balcony") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(14f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 15f)
                verticalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 15f)
                verticalLineTo(8f)
                arcTo(6f, 6f, 0f, false, false, 6f, 8f)
                horizontalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 15f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 15f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 8f)
                verticalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 15f)
                verticalLineToRelative(7f)
            }
}

public val LucideIcons.All.BalconyDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Balcony: ImageVector
    @Composable get() = BalconyDefinition.asImageVector()
