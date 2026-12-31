package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Hole") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.57f, 14f)
                arcToRelative(10f, 6f, 0f, false, true, 18.86f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 6.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 6.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.HoleDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Hole: ImageVector
    @Composable get() = HoleDefinition.asImageVector()
