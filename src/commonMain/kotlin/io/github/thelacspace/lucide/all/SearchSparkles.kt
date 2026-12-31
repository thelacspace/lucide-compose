package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SearchSparkles") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 3f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 2f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.419f, 14f)
                arcTo(8f, 8f, 0f, true, true, 10f, 3.062f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 6f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21f, 21f)
                lineToRelative(-4.34f, -4.34f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 8f)
                horizontalLineToRelative(-4f)
            }
}

public val LucideIcons.All.SearchSparklesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SearchSparkles: ImageVector
    @Composable get() = SearchSparklesDefinition.asImageVector()
