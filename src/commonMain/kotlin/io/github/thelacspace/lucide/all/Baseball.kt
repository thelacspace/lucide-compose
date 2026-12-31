package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Baseball") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                arcTo(10f, 10f, 0f, false, false, 12f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, 10f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(11.5f, 8.5f)
                lineToRelative(-2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14.5f, 17.5f)
                lineToRelative(-2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(17.5f, 14.5f)
                lineToRelative(-2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8.5f, 11.5f)
                lineToRelative(-2f, -2f)
            }
}

public val LucideIcons.All.BaseballDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Baseball: ImageVector
    @Composable get() = BaseballDefinition.asImageVector()
