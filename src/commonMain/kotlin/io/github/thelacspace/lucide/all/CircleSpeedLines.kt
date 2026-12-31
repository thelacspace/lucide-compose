package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleSpeedLines") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.338f, 17f)
                horizontalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.338f, 7f)
                horizontalLineTo(3.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 12.0f)
                arcToRelative(6.0f, 6.0f, 0f, true, false, 12.0f, 0f)
                arcToRelative(6.0f, 6.0f, 0f, true, false, -12.0f, 0f)
            }
}

public val LucideIcons.All.CircleSpeedLinesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleSpeedLines: ImageVector
    @Composable get() = CircleSpeedLinesDefinition.asImageVector()
