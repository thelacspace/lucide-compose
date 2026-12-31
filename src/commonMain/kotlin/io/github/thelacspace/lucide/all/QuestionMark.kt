package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("QuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 15f)
                curveToRelative(0f, -2.48f, 5f, -2.99f, 5f, -6.5f)
                arcToRelative(5f, 4.5f, 0f, false, false, -10f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 20f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.QuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.QuestionMark: ImageVector
    @Composable get() = QuestionMarkDefinition.asImageVector()
