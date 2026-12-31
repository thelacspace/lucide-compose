package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterV") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(6f, 4f)
                lineToRelative(5.765f, 15.835f)
                arcToRelative(.25f, .25f, 0f, false, false, .47f, 0f)
                lineTo(18f, 4f)
            }
}

public val LucideIcons.All.LetterVDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterV: ImageVector
    @Composable get() = LetterVDefinition.asImageVector()
