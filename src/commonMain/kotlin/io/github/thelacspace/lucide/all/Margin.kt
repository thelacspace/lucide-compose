package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Margin") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10.0f, 9.0f)
                horizontalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 6f)
                verticalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 6f)
                verticalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 21f)
                horizontalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 3f)
                horizontalLineToRelative(12f)
            }
}

public val LucideIcons.All.MarginDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Margin: ImageVector
    @Composable get() = MarginDefinition.asImageVector()
