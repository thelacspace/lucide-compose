package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("NavigationOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11.9f, 6.25f)
                lineToRelative(7.72f, -3.18f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, 1.31f)
                lineToRelative(-3.17f, 7.71f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16.1f, 16.1f)
                lineToRelative(-2.17f, 5.28f)
                arcToRelative(1f, 1f, 0f, false, true, -1.87f, -.04f)
                lineToRelative(-2.03f, -5.58f)
                arcToRelative(3f, 3f, 0f, false, false, -1.8f, -1.8f)
                lineToRelative(-5.71f, -2.08f)
                arcToRelative(1f, 1f, 0f, false, true, .1f, -1.8f)
                lineTo(7.9f, 7.9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
}

public val LucideIcons.All.NavigationOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.NavigationOff: ImageVector
    @Composable get() = NavigationOffDefinition.asImageVector()
