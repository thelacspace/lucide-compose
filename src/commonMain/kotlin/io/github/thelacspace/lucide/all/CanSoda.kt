package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CanSoda") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(17f, 22f)
                lineToRelative(1.664f, -2.496f)
                arcToRelative(2f, 2f, 0f, false, false, .336f, -1.11f)
                verticalLineTo(5.606f)
                arcToRelative(2f, 2f, 0f, false, false, -.336f, -1.11f)
                lineTo(17f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 22f)
                horizontalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 2f)
                horizontalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 17f)
                horizontalLineToRelative(14f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 7f)
                horizontalLineToRelative(14f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(7f, 22f)
                lineToRelative(-1.664f, -2.496f)
                arcTo(2f, 2f, 0f, false, true, 5f, 18.394f)
                verticalLineTo(5.606f)
                arcToRelative(2f, 2f, 0f, false, true, .336f, -1.11f)
                lineTo(7f, 2f)
            }
}

public val LucideIcons.All.CanSodaDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CanSoda: ImageVector
    @Composable get() = CanSodaDefinition.asImageVector()
