package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("IceSkate") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 3f)
                lineTo(6.45f, 4.585f)
                arcTo(2f, 2f, 0f, false, false, 5f, 6.51f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                arcToRelative(3f, 3f, 0f, false, false, -1.8f, -2.8f)
                lineTo(12f, 11f)
                lineToRelative(-3f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                lineTo(9f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 18f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 22f)
                horizontalLineToRelative(14f)
                curveToRelative(2.1f, 0f, 3.9f, -1.1f, 5f, -2.7f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 18f)
                verticalLineToRelative(4f)
            }
}

public val LucideIcons.All.IceSkateDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.IceSkate: ImageVector
    @Composable get() = IceSkateDefinition.asImageVector()
