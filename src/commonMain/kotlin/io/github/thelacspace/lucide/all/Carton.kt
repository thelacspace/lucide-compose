package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Carton") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 22f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, .539f, -1.367f)
                lineTo(16f, 6f)
                horizontalLineTo(8f)
                lineTo(5.539f, 8.633f)
                arcTo(2f, 2f, 0f, false, false, 5f, 10f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, -.539f, -1.367f)
                lineTo(16f, 6f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 10f)
                horizontalLineToRelative(8f)
            }
}

public val LucideIcons.All.CartonDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Carton: ImageVector
    @Composable get() = CartonDefinition.asImageVector()
