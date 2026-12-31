package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Shrimp") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 2f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, 3.227f, 1.798f)
                lineToRelative(6.17f, -.561f)
                arcTo(1f, 1f, 0f, true, true, 19.614f, 8f)
                horizontalLineTo(8.5f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, -5.63f, 9.75f)
                arcTo(6.5f, 6.5f, 0f, false, false, 8.5f, 21f)
                curveToRelative(1.38f, 0f, 2f, -.5f, 2.5f, -1f)
            }
            lucidePath(strokeWidth) {
                moveTo(10f, 8f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 22f)
                curveToRelative(-.5f, -.5f, -1.12f, -1f, -2.5f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -5f)
                horizontalLineTo(12f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, -7f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 16f)
                curveToRelative(-2f, 0f, -4.5f, -4f, -4f, -6f)
            }
}

public val LucideIcons.All.ShrimpDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Shrimp: ImageVector
    @Composable get() = ShrimpDefinition.asImageVector()
