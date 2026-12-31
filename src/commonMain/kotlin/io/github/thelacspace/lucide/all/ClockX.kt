package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ClockX") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 6f)
                verticalLineToRelative(6f)
                lineToRelative(3.034f, 1.517f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 21.95f)
                arcTo(10f, 10f, 0f, true, true, 21.95f, 13f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(17f, 17f)
                lineToRelative(5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 17f)
                lineToRelative(-5f, 5f)
            }
}

public val LucideIcons.All.ClockXDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ClockX: ImageVector
    @Composable get() = ClockXDefinition.asImageVector()
