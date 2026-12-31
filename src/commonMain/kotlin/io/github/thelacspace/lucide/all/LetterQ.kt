package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterQ") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4.0f, 12.0f)
                arcToRelative(8.0f, 8.0f, 0f, true, false, 16.0f, 0f)
                arcToRelative(8.0f, 8.0f, 0f, true, false, -16.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 20f)
                lineToRelative(-5f, -5f)
            }
}

public val LucideIcons.All.LetterQDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterQ: ImageVector
    @Composable get() = LetterQDefinition.asImageVector()
