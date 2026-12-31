package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HouseArrowLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.343f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-9f)
                arcToRelative(2f, 2f, 0f, false, true, .709f, -1.527f)
                lineToRelative(7f, -6f)
                arcToRelative(2f, 2f, 0f, false, true, 2.582f, 0f)
                lineToRelative(7f, 6f)
                arcTo(2f, 2f, 0f, false, true, 21f, 10.001f)
                verticalLineToRelative(2.354f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 15f)
                lineToRelative(-3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 18f)
                horizontalLineToRelative(-6f)
                lineToRelative(3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 21f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -.999f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, .857f, .485f)
            }
}

public val LucideIcons.All.HouseArrowLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HouseArrowLeft: ImageVector
    @Composable get() = HouseArrowLeftDefinition.asImageVector()
