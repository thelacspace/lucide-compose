package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("DatabaseMinus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 15f)
                verticalLineTo(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 19f)
                horizontalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                arcToRelative(9f, 3f, 0f, false, false, 18f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(9f, 3f, 0f, false, false, 10.318f, 2.968f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 5.0f)
                arcToRelative(9.0f, 3.0f, 0f, true, false, 18.0f, 0f)
                arcToRelative(9.0f, 3.0f, 0f, true, false, -18.0f, 0f)
            }
}

public val LucideIcons.All.DatabaseMinusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.DatabaseMinus: ImageVector
    @Composable get() = DatabaseMinusDefinition.asImageVector()
