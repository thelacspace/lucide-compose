package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Barrel") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10.5f, 2f)
                arcToRelative(34.5f, 34.5f, 0f, false, false, 0f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.5f, 2f)
                arcToRelative(34.5f, 34.5f, 0f, false, true, 0f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.67f, 17f)
                horizontalLineToRelative(14.67f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.67f, 7f)
                horizontalLineToRelative(14.67f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.23f, 3.06f)
                arcToRelative(19f, 19f, 0f, false, false, 0f, 17.88f)
                arcTo(2f, 2f, 0f, false, false, 8f, 22f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.77f, -1.06f)
                arcToRelative(19f, 19f, 0f, false, false, 0f, -17.88f)
                arcTo(2f, 2f, 0f, false, false, 16f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.77f, 1.06f)
            }
}

public val LucideIcons.All.BarrelDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Barrel: ImageVector
    @Composable get() = BarrelDefinition.asImageVector()
