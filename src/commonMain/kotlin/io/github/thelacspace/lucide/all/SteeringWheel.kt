package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SteeringWheel") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10.07f, 11.483f)
                lineTo(2.341f, 9.412f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                verticalLineToRelative(-8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.933f, 11.483f)
                lineToRelative(7.728f, -2.071f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 12.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.SteeringWheelDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SteeringWheel: ImageVector
    @Composable get() = SteeringWheelDefinition.asImageVector()
