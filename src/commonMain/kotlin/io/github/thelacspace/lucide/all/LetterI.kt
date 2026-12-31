package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterI") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 20f)
                verticalLineTo(4f)
            }
}

public val LucideIcons.All.LetterIDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterI: ImageVector
    @Composable get() = LetterIDefinition.asImageVector()
