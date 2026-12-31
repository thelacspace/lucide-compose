package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterU") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6f, 4f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(4f)
            }
}

public val LucideIcons.All.LetterUDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterU: ImageVector
    @Composable get() = LetterUDefinition.asImageVector()
