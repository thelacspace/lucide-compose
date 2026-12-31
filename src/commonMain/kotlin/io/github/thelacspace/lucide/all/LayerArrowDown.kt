package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LayerArrowDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 10f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, -.59f, .92f)
                lineToRelative(-5.077f, 2.308f)
            }
            lucidePath(strokeWidth) {
                moveTo(22.017f, 10.005f)
                arcToRelative(1f, 1f, 0f, false, false, -.597f, -.916f)
                lineToRelative(-8.59f, -3.91f)
                arcToRelative(2f, 2f, 0f, false, false, -1.66f, .001f)
                lineTo(2.6f, 9.08f)
                arcToRelative(1f, 1f, 0f, false, false, -.02f, 1.831f)
                lineToRelative(5.093f, 2.316f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 17f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.LayerArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LayerArrowDown: ImageVector
    @Composable get() = LayerArrowDownDefinition.asImageVector()
