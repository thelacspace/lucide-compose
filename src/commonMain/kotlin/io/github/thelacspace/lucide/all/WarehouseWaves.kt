package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WarehouseWaves") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 11f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, 1.132f, -1.803f)
                lineToRelative(7.95f, -3.974f)
                arcToRelative(2f, 2f, 0f, false, true, 1.837f, 0f)
                lineToRelative(7.948f, 3.974f)
                arcTo(2f, 2f, 0f, false, true, 22f, 8f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 11f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 16f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
}

public val LucideIcons.All.WarehouseWavesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WarehouseWaves: ImageVector
    @Composable get() = WarehouseWavesDefinition.asImageVector()
