package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ClockArrowDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 6f)
                verticalLineToRelative(6f)
                lineToRelative(2.422f, 1.211f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 21f)
                lineToRelative(-3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21f, 18f)
                lineToRelative(-3f, 3f)
                verticalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveTo(21.83f, 13.849f)
                arcToRelative(10f, 10f, 0f, true, false, -8.565f, 8.073f)
            }
}

public val LucideIcons.All.ClockArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ClockArrowDown: ImageVector
    @Composable get() = ClockArrowDownDefinition.asImageVector()
