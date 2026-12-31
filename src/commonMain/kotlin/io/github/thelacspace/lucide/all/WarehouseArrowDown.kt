package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WarehouseArrowDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(16f, 18f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 15f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12.344f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.133f, -1.803f)
                lineToRelative(-7.948f, -3.974f)
                arcToRelative(2f, 2f, 0f, false, false, -1.837f, 0f)
                lineToRelative(-7.95f, 3.974f)
                arcTo(2f, 2f, 0f, false, false, 2f, 8f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(9.355f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineToRelative(9.536f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 17f)
                horizontalLineToRelative(6.126f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 21f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.126f)
            }
}

public val LucideIcons.All.WarehouseArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WarehouseArrowDown: ImageVector
    @Composable get() = WarehouseArrowDownDefinition.asImageVector()
