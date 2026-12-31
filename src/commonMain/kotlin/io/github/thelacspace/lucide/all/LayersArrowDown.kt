package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LayersArrowDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                verticalLineToRelative(15f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, .58f, .91f)
                lineToRelative(5.093f, 2.316f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -.59f, .92f)
                lineToRelative(-5.077f, 2.308f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 10.37f)
                lineTo(2.6f, 7.91f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.831f)
                lineToRelative(8.57f, -3.9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.66f, .001f)
                lineToRelative(8.59f, 3.91f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.831f)
                lineToRelative(-5.392f, 2.45f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 19f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.LayersArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LayersArrowDown: ImageVector
    @Composable get() = LayersArrowDownDefinition.asImageVector()
