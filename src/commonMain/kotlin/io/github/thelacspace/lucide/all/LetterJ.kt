package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterJ") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 4f)
                verticalLineToRelative(11f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
            }
}

public val LucideIcons.All.LetterJDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterJ: ImageVector
    @Composable get() = LetterJDefinition.asImageVector()
