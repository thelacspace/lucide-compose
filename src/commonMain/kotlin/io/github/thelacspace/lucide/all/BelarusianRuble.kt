package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BelarusianRuble") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 16f)
                horizontalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
            }
}

public val LucideIcons.All.BelarusianRubleDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BelarusianRuble: ImageVector
    @Composable get() = BelarusianRubleDefinition.asImageVector()
