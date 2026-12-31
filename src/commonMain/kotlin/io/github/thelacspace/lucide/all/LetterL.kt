package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterL") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6f, 4f)
                verticalLineToRelative(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(11f)
            }
}

public val LucideIcons.All.LetterLDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterL: ImageVector
    @Composable get() = LetterLDefinition.asImageVector()
