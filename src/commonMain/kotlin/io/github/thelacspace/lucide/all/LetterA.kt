package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterA") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17.117f, 14f)
                horizontalLineTo(6.883f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(4f, 20f)
                lineToRelative(7.55f, -15.712f)
                arcToRelative(.5f, .5f, 0f, false, true, .9f, 0f)
                lineTo(20f, 20f)
            }
}

public val LucideIcons.All.LetterADefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterA: ImageVector
    @Composable get() = LetterADefinition.asImageVector()
