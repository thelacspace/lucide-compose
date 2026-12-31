package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterZ") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6f, 4f)
                horizontalLineToRelative(11.5f)
                arcToRelative(.5f, .5f, 0f, false, true, .387f, .817f)
                lineTo(6.114f, 19.183f)
                arcToRelative(.5f, .5f, 0f, false, false, .387f, .817f)
                horizontalLineTo(18f)
            }
}

public val LucideIcons.All.LetterZDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterZ: ImageVector
    @Composable get() = LetterZDefinition.asImageVector()
