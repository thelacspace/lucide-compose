package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BotCheck") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 13f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 19f)
                lineToRelative(2f, 2f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 14f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 13.5f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 13f)
                verticalLineToRelative(2f)
            }
}

public val LucideIcons.All.BotCheckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BotCheck: ImageVector
    @Composable get() = BotCheckDefinition.asImageVector()
