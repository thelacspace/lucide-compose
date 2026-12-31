package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LetterSpacing") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 14f)
                horizontalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 16f)
                lineToRelative(3.453f, -7.648f)
                arcToRelative(.6f, .6f, 0f, false, true, 1.094f, .001f)
                lineTo(16f, 16f)
            }
}

public val LucideIcons.All.LetterSpacingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LetterSpacing: ImageVector
    @Composable get() = LetterSpacingDefinition.asImageVector()
