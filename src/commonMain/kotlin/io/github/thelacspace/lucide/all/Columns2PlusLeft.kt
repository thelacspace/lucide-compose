package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Columns2PlusLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 5.536f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-.535f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 15f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 12f)
                horizontalLineTo(2f)
            }
}

public val LucideIcons.All.Columns2PlusLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Columns2PlusLeft: ImageVector
    @Composable get() = Columns2PlusLeftDefinition.asImageVector()
