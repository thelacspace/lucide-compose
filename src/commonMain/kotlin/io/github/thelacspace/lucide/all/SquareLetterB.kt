package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareLetterB") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                horizontalLineToRelative(4.846f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, 1.523f, .586f)
                arcToRelative(2f, 2f, 0f, false, true, .001f, 2.828f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -1.524f, .586f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, true, -.5f, -.5f)
                verticalLineToRelative(-7f)
                arcToRelative(.5f, .5f, 0f, false, true, .5f, -.5f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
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

public val LucideIcons.All.SquareLetterBDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareLetterB: ImageVector
    @Composable get() = SquareLetterBDefinition.asImageVector()
