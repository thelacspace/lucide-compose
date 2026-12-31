package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Superscript") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 17f)
                lineTo(3f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 10f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(.5f, .5f, 0f, false, true, -.5f, -.5f)
                curveToRelative(0f, -2.68f, 4f, -2.932f, 4f, -5.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 17f)
                lineTo(13f, 7f)
            }
}

public val LucideIcons.All.SuperscriptDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Superscript: ImageVector
    @Composable get() = SuperscriptDefinition.asImageVector()
