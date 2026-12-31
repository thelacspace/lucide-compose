package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Salad") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19.496f, 12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, .399f, -2.214f)
                arcTo(2f, 2f, 0f, false, false, 20.32f, 6.5f)
                arcTo(2f, 2f, 0f, false, false, 19f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, .68f)
                arcToRelative(2f, 2f, 0f, false, false, -3.287f, .424f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.189f, 2.06f)
                arcTo(3f, 3f, 0f, false, false, 12f, 12f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, -.99f, 1.133f)
                arcTo(9f, 9f, 0f, false, false, 12f, 21f)
                arcToRelative(9f, 9f, 0f, false, false, 8.99f, -7.867f)
                arcTo(1f, 1f, 0f, false, false, 20f, 12f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 21f)
                horizontalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.85f, 6.907f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.05f, 12f)
            }
}

public val LucideIcons.All.SaladDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Salad: ImageVector
    @Composable get() = SaladDefinition.asImageVector()
