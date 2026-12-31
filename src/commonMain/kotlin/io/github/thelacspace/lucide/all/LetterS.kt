package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterS") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 4f)
                horizontalLineToRelative(-7f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(6f)
            }
}

public val LucideIcons.All.LetterSDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterS: ImageVector
    @Composable get() = LetterSDefinition.asImageVector()
