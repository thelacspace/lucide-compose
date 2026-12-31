package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterC") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19f, 6.708f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 10.584f)
            }
}

public val LucideIcons.All.LetterCDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterC: ImageVector
    @Composable get() = LetterCDefinition.asImageVector()
