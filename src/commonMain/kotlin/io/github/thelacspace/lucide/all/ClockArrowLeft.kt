package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ClockArrowLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 6f)
                verticalLineToRelative(6f)
                lineToRelative(2.229f, 1.114f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.265f, 21.92f)
                arcToRelative(10f, 10f, 0f, true, true, 8.565f, -8.073f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 18f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 15f)
                lineToRelative(-3f, 3f)
                lineToRelative(3f, 3f)
            }
}

public val LucideIcons.All.ClockArrowLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ClockArrowLeft: ImageVector
    @Composable get() = ClockArrowLeftDefinition.asImageVector()
