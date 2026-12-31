package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("DisplayPort") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 12.167f)
                arcToRelative(2f, 2f, 0f, false, false, .59f, 1.421f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2.708f, 13.706f)
                lineToRelative(1.588f, 1.588f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.414f, 15.412f)
                arcToRelative(2f, 2f, 0f, false, false, 1.42f, .588f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 16f)
                horizontalLineToRelative(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 12f)
                horizontalLineToRelative(10f)
            }
}

public val LucideIcons.All.DisplayPortDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.DisplayPort: ImageVector
    @Composable get() = DisplayPortDefinition.asImageVector()
