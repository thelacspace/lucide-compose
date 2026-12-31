package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MaterialRollOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(16.067f, 16.073f)
                arcTo(6.4f, 6.4f, 0f, false, false, 16f, 17f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.8f, 1.8f, -5f, 4f, -5f)
                arcToRelative(2f, 4f, 0f, false, true, -1.2f, -7.2f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.657f, 12f)
                horizontalLineTo(20f)
                arcToRelative(2f, 4f, 0f, false, true, -2f, -4f)
                arcToRelative(2f, 4f, 0f, false, true, 2f, -4f)
                arcToRelative(2f, 4f, 0f, false, true, 2f, 4f)
                arcToRelative(2f, 4f, 0f, false, true, -2f, 4f)
                arcToRelative(3.37f, 3.37f, 0f, false, false, -1.808f, .534f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 4f)
                horizontalLineTo(9.657f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(6f)
            }
}

public val LucideIcons.All.MaterialRollOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MaterialRollOff: ImageVector
    @Composable get() = MaterialRollOffDefinition.asImageVector()
