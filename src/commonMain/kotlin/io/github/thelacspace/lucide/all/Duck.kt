package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Duck") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 7.5f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.744f, 6f)
                horizontalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                horizontalLineToRelative(-2.758f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 18f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7.5f)
                arcToRelative(.5f, .5f, 0f, false, false, .3f, -.9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 5.117f, .197f)
                arcTo(4.75f, 4.75f, 0f, false, true, 20f, 16f)
                arcToRelative(8f, 6f, 0f, false, true, -15.87f, 1.1f)
            }
}

public val LucideIcons.All.DuckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Duck: ImageVector
    @Composable get() = DuckDefinition.asImageVector()
