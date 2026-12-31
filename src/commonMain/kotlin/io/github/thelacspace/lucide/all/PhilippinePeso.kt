package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PhilippinePeso") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4f, 12f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 8f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 20f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(6f)
            }
}

public val LucideIcons.All.PhilippinePesoDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PhilippinePeso: ImageVector
    @Composable get() = PhilippinePesoDefinition.asImageVector()
