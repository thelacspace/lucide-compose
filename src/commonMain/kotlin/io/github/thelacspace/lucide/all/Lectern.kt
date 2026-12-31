package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Lectern") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 13f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 1.901f, -1.38f)
                lineToRelative(1.057f, -4.333f)
                arcTo(1f, 1f, 0f, false, false, 21f, 6f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -.958f, 1.287f)
                lineTo(3.1f, 11.621f)
                arcTo(2f, 2f, 0f, false, false, 5.001f, 13f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 22f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 22f)
                horizontalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 6f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-3f)
            }
}

public val LucideIcons.All.LecternDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Lectern: ImageVector
    @Composable get() = LecternDefinition.asImageVector()
