package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Moped") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(18.16f, 14.12f)
                lineToRelative(-2.927f, -8.447f)
                arcTo(1f, 1f, 0f, false, false, 14.288f, 5f)
                horizontalLineTo(13f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 10f)
                arcToRelative(7f, 7f, 0f, false, false, -6.928f, 6f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 10f)
                horizontalLineToRelative(5.5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.747f, 1.795f)
                lineToRelative(1.669f, 3.803f)
                arcTo(1f, 1f, 0f, false, true, 11.01f, 17f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 17.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 17.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.MopedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Moped: ImageVector
    @Composable get() = MopedDefinition.asImageVector()
