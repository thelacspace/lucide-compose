package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterR") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 12f)
                lineToRelative(4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                horizontalLineTo(9.5f)
                arcToRelative(.5f, .5f, 0f, false, false, -.5f, .5f)
                verticalLineTo(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterRDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterR: ImageVector
    @Composable get() = CircleLetterRDefinition.asImageVector()
