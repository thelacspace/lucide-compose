package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChocolateBar") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 12f)
                verticalLineTo(4.4f)
                arcToRelative(.4f, .4f, 0f, false, false, -.4f, -.4f)
                arcTo(1.6f, 1.6f, 0f, false, true, 15f, 2.4f)
                arcToRelative(.4f, .4f, 0f, false, false, -.4f, -.4f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, -.9f, -.203f)
                lineToRelative(-1.2f, -.594f)
                arcToRelative(2f, 2f, 0f, false, false, -1.8f, 0f)
                lineToRelative(-1.2f, .594f)
                arcToRelative(2f, 2f, 0f, false, true, -1.8f, 0f)
                lineToRelative(-1.2f, -.594f)
                arcToRelative(2f, 2f, 0f, false, false, -1.8f, 0f)
                lineToRelative(-1.2f, .594f)
                arcToRelative(2f, 2f, 0f, false, true, -.9f, .198f)
                arcTo(1f, 1f, 0f, false, true, 5f, 16f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 16.748f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3.252f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 7f)
                horizontalLineToRelative(10f)
            }
}

public val LucideIcons.All.ChocolateBarDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChocolateBar: ImageVector
    @Composable get() = ChocolateBarDefinition.asImageVector()
