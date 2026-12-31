package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterU") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 8f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterUDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterU: ImageVector
    @Composable get() = CircleLetterUDefinition.asImageVector()
