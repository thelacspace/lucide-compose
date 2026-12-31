package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20.4f, 20.4f)
                arcToRelative(2f, 2f, 0f, false, true, -1.4f, .6f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, .59f, -1.41f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 15.3f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8.7f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 22f)
                lineTo(2f, 2f)
            }
}

public val LucideIcons.All.SquareOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareOff: ImageVector
    @Composable get() = SquareOffDefinition.asImageVector()
