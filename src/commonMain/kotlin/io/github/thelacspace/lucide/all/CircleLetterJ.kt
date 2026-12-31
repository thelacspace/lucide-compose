package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterJ") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 8f)
                verticalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -5f, 0f)
                verticalLineTo(13f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterJDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterJ: ImageVector
    @Composable get() = CircleLetterJDefinition.asImageVector()
