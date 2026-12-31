package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterP") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(15f)
            }
}

public val LucideIcons.All.LetterPDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterP: ImageVector
    @Composable get() = LetterPDefinition.asImageVector()
