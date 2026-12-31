package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ExclamationMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 15f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 20f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.ExclamationMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ExclamationMark: ImageVector
    @Composable get() = ExclamationMarkDefinition.asImageVector()
