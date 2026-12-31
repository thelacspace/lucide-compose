package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ImageExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(16.99f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.286f, 11.49f)
                arcToRelative(2f, 2f, 0f, false, false, -2.2f, .424f)
                lineTo(6f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.99f, 13f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.99f, 21f)
                horizontalLineTo(21f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 9.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.ImageExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ImageExclamationPoint: ImageVector
    @Composable get() = ImageExclamationPointDefinition.asImageVector()
