package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("StrokeLineJoinMiter") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 21f)
                verticalLineToRelative(-2.002f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 13f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 13f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
            }
}

public val LucideIcons.All.StrokeLineJoinMiterDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.StrokeLineJoinMiter: ImageVector
    @Composable get() = StrokeLineJoinMiterDefinition.asImageVector()
