package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonRunning") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 21f)
                verticalLineToRelative(-3.599f)
                arcToRelative(2f, 2f, 0f, false, false, -.857f, -1.64f)
                lineToRelative(-1.886f, -1.314f)
                arcToRelative(2f, 2f, 0f, false, true, -.74f, -2.317f)
                lineTo(12f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 11f)
                horizontalLineToRelative(-2.173f)
                arcToRelative(1f, 1f, 0f, false, true, -.835f, -.45f)
                lineTo(14.904f, 8.9f)
                arcToRelative(2f, 2f, 0f, false, false, -1.67f, -.9f)
                horizontalLineTo(9.597f)
                arcToRelative(2f, 2f, 0f, false, false, -1.485f, .66f)
                lineTo(6f, 11f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 19f)
                horizontalLineToRelative(2.354f)
                arcToRelative(2f, 2f, 0f, false, false, 1.725f, -.988f)
                lineToRelative(.58f, -.988f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonRunningDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonRunning: ImageVector
    @Composable get() = PersonRunningDefinition.asImageVector()
