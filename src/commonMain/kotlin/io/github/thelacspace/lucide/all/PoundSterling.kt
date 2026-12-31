package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PoundSterling") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(7f)
            }
}

public val LucideIcons.All.PoundSterlingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PoundSterling: ImageVector
    @Composable get() = PoundSterlingDefinition.asImageVector()
