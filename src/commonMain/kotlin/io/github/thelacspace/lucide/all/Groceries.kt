package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Groceries") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 15f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.424f, 11.095f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, .471f, -2.309f)
                arcToRelative(2f, 2f, 0f, false, false, .424f, -3.286f)
                arcToRelative(2f, 2f, 0f, false, false, -2.143f, -3.322f)
                arcToRelative(2f, 2f, 0f, false, false, -.676f, .502f)
                arcToRelative(2f, 2f, 0f, false, false, -3.287f, .424f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.189f, 2.06f)
                arcTo(3f, 3f, 0f, false, false, 12f, 11f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 12.006f)
                arcTo(1f, 1f, 0f, false, true, 4.994f, 11f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 11f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(4f, 4f, 0f, false, true, 3.584f, 2.222f)
            }
}

public val LucideIcons.All.GroceriesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Groceries: ImageVector
    @Composable get() = GroceriesDefinition.asImageVector()
