package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ClockArrowRight") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 6f)
                verticalLineToRelative(6f)
                lineToRelative(2.422f, 1.211f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.85f, 21.83f)
                arcToRelative(10f, 10f, 0f, true, true, 8.07f, -8.566f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 15f)
                lineToRelative(3f, 3f)
                lineToRelative(-3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 18f)
                horizontalLineToRelative(-6f)
            }
}

public val LucideIcons.All.ClockArrowRightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ClockArrowRight: ImageVector
    @Composable get() = ClockArrowRightDefinition.asImageVector()
