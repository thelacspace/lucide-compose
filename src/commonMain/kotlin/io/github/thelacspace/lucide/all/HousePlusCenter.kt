package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HousePlusCenter") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, .709f, -1.528f)
                lineToRelative(7f, -6f)
                arcToRelative(2f, 2f, 0f, false, true, 2.582f, 0f)
                lineToRelative(7f, 6f)
                arcTo(2f, 2f, 0f, false, true, 21f, 10f)
                verticalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 10f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 13f)
                horizontalLineToRelative(6f)
            }
}

public val LucideIcons.All.HousePlusCenterDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HousePlusCenter: ImageVector
    @Composable get() = HousePlusCenterDefinition.asImageVector()
