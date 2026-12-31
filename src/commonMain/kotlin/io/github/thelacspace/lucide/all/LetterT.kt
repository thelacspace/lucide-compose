package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterT") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 20f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 4f)
                horizontalLineToRelative(14f)
            }
}

public val LucideIcons.All.LetterTDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterT: ImageVector
    @Composable get() = LetterTDefinition.asImageVector()
