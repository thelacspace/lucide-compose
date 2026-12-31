package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WindArrowDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 3f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.8f, 20.6f)
                arcTo(2f, 2f, 0f, true, false, 14f, 17f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2f, 4f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 6f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.WindArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WindArrowDown: ImageVector
    @Composable get() = WindArrowDownDefinition.asImageVector()
