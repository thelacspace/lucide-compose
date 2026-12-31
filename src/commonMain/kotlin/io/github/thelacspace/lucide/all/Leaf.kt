package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Leaf") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                arcToRelative(25.9f, 25.9f, 0f, false, false, -1.04f, -7.281f)
                arcToRelative(1f, 1f, 0f, false, false, -1.755f, -.325f)
                curveTo(15.833f, 5.5f, 13f, 5.5f, 9.8f, 6.1f)
                arcTo(7f, 7f, 0f, false, false, 11f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                arcToRelative(5f, 5f, 0f, false, true, 2.911f, -4.544f)
                curveTo(7.613f, 15.212f, 8.351f, 15.24f, 11f, 13f)
            }
}

public val LucideIcons.All.LeafDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Leaf: ImageVector
    @Composable get() = LeafDefinition.asImageVector()
