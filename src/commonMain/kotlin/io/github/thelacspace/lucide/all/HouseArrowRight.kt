package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HouseArrowRight") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.353f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-9f)
                arcToRelative(2f, 2f, 0f, false, true, .709f, -1.528f)
                lineToRelative(7f, -6f)
                arcToRelative(2f, 2f, 0f, false, true, 2.582f, 0f)
                lineToRelative(7f, 6f)
                arcTo(2f, 2f, 0f, false, true, 21f, 10f)
                verticalLineToRelative(2.344f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.87f, 12.508f)
                arcTo(1f, 1f, 0f, false, false, 14f, 12f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(17.999f, 21f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20.999f, 18f)
                lineToRelative(-3f, -3f)
            }
}

public val LucideIcons.All.HouseArrowRightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HouseArrowRight: ImageVector
    @Composable get() = HouseArrowRightDefinition.asImageVector()
