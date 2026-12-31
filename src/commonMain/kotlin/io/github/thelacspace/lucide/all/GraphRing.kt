package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GraphRing") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17.006f, 19.241f)
                arcToRelative(8f, 8f, 0f, false, true, -10.011f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.919f, 14.143f)
                arcToRelative(8f, 8f, 0f, false, false, -4.971f, -8.583f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.081f, 14.143f)
                arcTo(8f, 8f, 0f, false, true, 9.052f, 5.56f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 5.001f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 17.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 17.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.GraphRingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GraphRing: ImageVector
    @Composable get() = GraphRingDefinition.asImageVector()
