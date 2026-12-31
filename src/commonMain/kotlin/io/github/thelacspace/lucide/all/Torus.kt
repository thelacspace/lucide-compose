package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Torus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9.0f, 11.0f)
                arcToRelative(3.0f, 2.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 2.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.5f)
                arcToRelative(10.0f, 8.5f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 8.5f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.TorusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Torus: ImageVector
    @Composable get() = TorusDefinition.asImageVector()
