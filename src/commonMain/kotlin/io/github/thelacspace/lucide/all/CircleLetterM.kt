package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterM") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(8f, 16.001f)
                verticalLineToRelative(-7.5f)
                arcToRelative(.5f, .5f, 0f, false, true, .9f, -.3f)
                lineToRelative(2.7f, 3.599f)
                arcToRelative(.5f, .5f, 0f, false, false, .8f, 0f)
                lineToRelative(2.7f, -3.6f)
                arcToRelative(.5f, .5f, 0f, false, true, .9f, .3f)
                verticalLineToRelative(7.501f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterMDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterM: ImageVector
    @Composable get() = CircleLetterMDefinition.asImageVector()
