package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WarehouseLock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14.684f, 9f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 16f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 9.529f)
                verticalLineToRelative(-1.53f)
                arcToRelative(2f, 2f, 0f, false, false, -1.133f, -1.802f)
                lineToRelative(-7.948f, -3.974f)
                arcToRelative(2f, 2f, 0f, false, false, -1.837f, 0f)
                lineToRelative(-7.95f, 3.974f)
                arcTo(2f, 2f, 0f, false, false, 2f, 8f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6.1f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineToRelative(6.001f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 17f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 16.0f)
                horizontalLineToRelative(6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.WarehouseLockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WarehouseLock: ImageVector
    @Composable get() = WarehouseLockDefinition.asImageVector()
