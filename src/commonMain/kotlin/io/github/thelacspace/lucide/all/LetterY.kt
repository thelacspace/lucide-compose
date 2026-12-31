package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterY") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 4f)
                lineToRelative(6f, 8f)
                lineToRelative(6f, -8f)
            }
}

public val LucideIcons.All.LetterYDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterY: ImageVector
    @Composable get() = LetterYDefinition.asImageVector()
