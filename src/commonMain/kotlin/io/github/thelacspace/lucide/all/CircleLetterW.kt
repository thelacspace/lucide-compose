package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterW") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(16f, 8f)
                lineToRelative(-1.591f, 7.598f)
                arcToRelative(.497f, .497f, 0f, false, true, -.97f, .038f)
                lineToRelative(-.96f, -3.276f)
                arcToRelative(.5f, .5f, 0f, false, false, -.959f, 0f)
                lineToRelative(-.96f, 3.276f)
                arcToRelative(.496f, .496f, 0f, false, true, -.969f, -.038f)
                lineTo(8f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterWDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterW: ImageVector
    @Composable get() = CircleLetterWDefinition.asImageVector()
