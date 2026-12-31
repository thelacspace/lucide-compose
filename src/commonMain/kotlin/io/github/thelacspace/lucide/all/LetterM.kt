package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterM") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4f, 20f)
                verticalLineTo(4.253f)
                arcToRelative(.25f, .25f, 0f, false, true, .454f, -.144f)
                lineToRelative(6.727f, 9.467f)
                arcToRelative(1f, 1f, 0f, false, false, 1.63f, 0f)
                lineToRelative(6.735f, -9.468f)
                arcToRelative(.25f, .25f, 0f, false, true, .454f, .145f)
                verticalLineTo(20f)
            }
}

public val LucideIcons.All.LetterMDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterM: ImageVector
    @Composable get() = LetterMDefinition.asImageVector()
