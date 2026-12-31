package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GraphPath") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10.628f, 11.163f)
                lineToRelative(3.744f, 2.674f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16.895f, 13.21f)
                lineToRelative(2.21f, -4.42f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5.163f, 15.372f)
                lineToRelative(2.674f, -3.744f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 15.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.0f, 7.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 17.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 10.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.GraphPathDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GraphPath: ImageVector
    @Composable get() = GraphPathDefinition.asImageVector()
