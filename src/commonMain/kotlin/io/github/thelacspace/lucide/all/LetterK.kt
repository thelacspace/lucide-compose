package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterK") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 4f)
                lineTo(6f, 15f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 20f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 12f)
                lineToRelative(8f, 8f)
            }
}

public val LucideIcons.All.LetterKDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterK: ImageVector
    @Composable get() = LetterKDefinition.asImageVector()
