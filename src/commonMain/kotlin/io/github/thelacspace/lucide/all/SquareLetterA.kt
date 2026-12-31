package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareLetterA") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(8f, 16f)
                lineToRelative(3.453f, -7.648f)
                arcToRelative(.6f, .6f, 0f, false, true, 1.094f, 0f)
                lineTo(16f, 16f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 14f)
                horizontalLineTo(9f)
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

public val LucideIcons.All.SquareLetterADefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareLetterA: ImageVector
    @Composable get() = SquareLetterADefinition.asImageVector()
