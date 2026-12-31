package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ZapOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10.768f, 5.111f)
                lineTo(13.44f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.474f, 1.561f)
                lineToRelative(-1.633f, 4.625f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18.889f, 13.232f)
                lineToRelative(.672f, -.672f)
                arcTo(1.5f, 1.5f, 0f, false, false, 18.5f, 10f)
                horizontalLineToRelative(-2.844f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(7.94f, 7.94f)
                lineToRelative(-3.5f, 3.499f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 14f)
                horizontalLineToRelative(4.002f)
                arcToRelative(.5f, .5f, 0f, false, true, .471f, .666f)
                lineTo(8.086f, 20f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.475f, 1.56f)
                lineToRelative(5.5f, -5.5f)
            }
}

public val LucideIcons.All.ZapOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ZapOff: ImageVector
    @Composable get() = ZapOffDefinition.asImageVector()
