package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MaterialRoll") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20f, 12f)
                curveToRelative(-2.2f, 0f, -4f, 2.2f, -4f, 5f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.8f, 1.8f, -5f, 4f, -5f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 4f)
                horizontalLineTo(6f)
                arcToRelative(2f, 4f, 0f, false, false, 0f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.0f, 8.0f)
                arcToRelative(2.0f, 4.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 4.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.MaterialRollDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MaterialRoll: ImageVector
    @Composable get() = MaterialRollDefinition.asImageVector()
