package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BowlChopsticks") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(14f, 12f)
                lineToRelative(4f, -9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 5f)
                lineToRelative(-4f, 7f)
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
                moveTo(5f, 11.95f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 5f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 21f)
                horizontalLineToRelative(10f)
            }
}

public val LucideIcons.All.BowlChopsticksDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BowlChopsticks: ImageVector
    @Composable get() = BowlChopsticksDefinition.asImageVector()
