package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterD") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 4f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(6.406f)
                arcTo(.406f, .406f, 0f, false, true, 6f, 19.594f)
                verticalLineTo(4.406f)
                arcTo(.406f, .406f, 0f, false, true, 6.406f, 4f)
                close()
            }
}

public val LucideIcons.All.LetterDDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterD: ImageVector
    @Composable get() = LetterDDefinition.asImageVector()
