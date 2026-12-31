package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterW") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(21f, 4f)
                lineToRelative(-4.794f, 15.821f)
                arcToRelative(.25f, .25f, 0f, false, true, -.471f, .021f)
                lineToRelative(-3.503f, -8.685f)
                arcToRelative(.25f, .25f, 0f, false, false, -.464f, 0f)
                lineToRelative(-3.503f, 8.685f)
                arcToRelative(.25f, .25f, 0f, false, true, -.47f, -.021f)
                lineTo(3f, 4f)
            }
}

public val LucideIcons.All.LetterWDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterW: ImageVector
    @Composable get() = LetterWDefinition.asImageVector()
