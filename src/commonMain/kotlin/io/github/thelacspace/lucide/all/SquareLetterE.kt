package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareLetterE") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 8f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, false, -.5f, .5f)
                verticalLineToRelative(7f)
                arcToRelative(.5f, .5f, 0f, false, false, .5f, .5f)
                horizontalLineTo(15f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 3.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.SquareLetterEDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareLetterE: ImageVector
    @Composable get() = SquareLetterEDefinition.asImageVector()
