package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Numbers") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10f, 4f)
                lineToRelative(2.6f, -1.95f)
                arcToRelative(.25f, .25f, 0f, false, true, .4f, .2f)
                verticalLineTo(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 14.535f)
                arcTo(4f, 4f, 0f, false, true, 18f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -.535f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 22f)
                horizontalLineTo(4.5f)
                arcToRelative(.5f, .5f, 0f, false, true, -.5f, -.5f)
                curveToRelative(0f, -2.68f, 4f, -2.932f, 4f, -5.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 1f)
            }
}

public val LucideIcons.All.NumbersDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Numbers: ImageVector
    @Composable get() = NumbersDefinition.asImageVector()
