package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterX") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(18f, 4f)
                lineTo(6f, 20f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 4f)
                lineToRelative(12f, 16f)
            }
}

public val LucideIcons.All.LetterXDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterX: ImageVector
    @Composable get() = LetterXDefinition.asImageVector()
