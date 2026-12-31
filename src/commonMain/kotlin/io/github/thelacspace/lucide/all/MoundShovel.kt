package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MoundShovel") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(16f, 16f)
                lineToRelative(1.553f, -3.106f)
                arcToRelative(1f, 1f, 0f, false, false, -.447f, -1.341f)
                lineToRelative(-2.212f, -1.106f)
                arcToRelative(1f, 1f, 0f, false, false, -1.341f, .447f)
                lineToRelative(-1.193f, 2.387f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 3f)
                lineToRelative(-4f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 21f)
                arcToRelative(1f, 1f, 0f, false, false, .599f, -1.801f)
                curveToRelative(-1.333f, -.998f, -.992f, -4.21f, -3.599f, -4.199f)
                curveToRelative(-1.271f, .006f, -1.5f, 1f, -2f, 1f)
                curveToRelative(-2.5f, 0f, -3.209f, -4f, -6.5f, -4f)
                curveToRelative(-5.106f, 0f, -4f, 5.107f, -7.059f, 7.17f)
                arcTo(1f, 1f, 0f, false, false, 3f, 21f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 4f)
                lineToRelative(-4f, -2f)
            }
}

public val LucideIcons.All.MoundShovelDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MoundShovel: ImageVector
    @Composable get() = MoundShovelDefinition.asImageVector()
