package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Letters") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 8f)
                horizontalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 15.354f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 5.292f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 18f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                horizontalLineTo(3.5f)
                arcToRelative(.5f, .5f, 0f, false, true, -.5f, -.5f)
                verticalLineToRelative(-7f)
                arcToRelative(.5f, .5f, 0f, false, true, .5f, -.5f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 10f)
                lineToRelative(3.453f, -7.648f)
                arcToRelative(.6f, .6f, 0f, false, true, 1.094f, 0f)
                lineTo(16f, 10f)
            }
}

public val LucideIcons.All.LettersDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Letters: ImageVector
    @Composable get() = LettersDefinition.asImageVector()
