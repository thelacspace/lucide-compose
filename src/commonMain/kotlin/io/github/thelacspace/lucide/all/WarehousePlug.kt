package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WarehousePlug") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.355f, 9f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 15f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 20f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 15f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 20f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(22.003f, 8.537f)
                lineTo(22f, 8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.133f, -1.803f)
                lineToRelative(-7.948f, -3.974f)
                arcToRelative(2f, 2f, 0f, false, false, -1.837f, 0f)
                lineToRelative(-7.95f, 3.974f)
                arcTo(2f, 2f, 0f, false, false, 2f, 8f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6.804f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineToRelative(5.001f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 17f)
                horizontalLineToRelative(4f)
            }
}

public val LucideIcons.All.WarehousePlugDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WarehousePlug: ImageVector
    @Composable get() = WarehousePlugDefinition.asImageVector()
