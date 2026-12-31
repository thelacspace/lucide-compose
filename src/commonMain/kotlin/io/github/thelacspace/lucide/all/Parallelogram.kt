package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Parallelogram") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, .95f, 1.314f)
                lineTo(16.9f, 19.627f)
                arcTo(2f, 2f, 0f, false, true, 15f, 21f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -.95f, -1.314f)
                lineTo(7.1f, 4.373f)
                arcTo(2f, 2f, 0f, false, true, 9f, 3f)
                close()
            }
}

public val LucideIcons.All.ParallelogramDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Parallelogram: ImageVector
    @Composable get() = ParallelogramDefinition.asImageVector()
