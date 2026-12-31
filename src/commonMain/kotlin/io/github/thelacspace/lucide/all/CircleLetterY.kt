package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterY") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(9f, 8f)
                lineToRelative(3f, 4f)
                lineToRelative(3f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterYDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterY: ImageVector
    @Composable get() = CircleLetterYDefinition.asImageVector()
