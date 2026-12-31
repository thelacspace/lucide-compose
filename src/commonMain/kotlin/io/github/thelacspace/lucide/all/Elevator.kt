package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Elevator") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(18f, 10f)
                lineToRelative(2f, -2f)
                lineToRelative(2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 14f)
                lineToRelative(2f, 2f)
                lineToRelative(2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 19f)
                horizontalLineToRelative(14f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 19f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 5f)
                verticalLineToRelative(14f)
            }
}

public val LucideIcons.All.ElevatorDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Elevator: ImageVector
    @Composable get() = ElevatorDefinition.asImageVector()
