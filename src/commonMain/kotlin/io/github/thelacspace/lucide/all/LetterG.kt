package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterG") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19f, 6.708f)
                arcToRelative(8f, 8f, 0f, true, false, -.526f, 11.126f)
                curveToRelative(.355f, -.333f, .526f, -.811f, .526f, -1.299f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4f)
            }
}

public val LucideIcons.All.LetterGDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterG: ImageVector
    @Composable get() = LetterGDefinition.asImageVector()
