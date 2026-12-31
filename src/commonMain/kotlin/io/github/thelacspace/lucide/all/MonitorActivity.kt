package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MonitorActivity") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 17f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 10f)
                horizontalLineToRelative(-2.315f)
                arcToRelative(1f, 1f, 0f, false, false, -.932f, .64f)
                lineToRelative(-.787f, 2.034f)
                arcToRelative(.5f, .5f, 0f, false, true, -.932f, 0f)
                lineToRelative(-2.068f, -5.348f)
                arcToRelative(.5f, .5f, 0f, false, false, -.932f, 0f)
                lineToRelative(-.787f, 2.035f)
                arcToRelative(1f, 1f, 0f, false, true, -.932f, .639f)
                horizontalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 21f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 3.0f)
                horizontalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.MonitorActivityDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MonitorActivity: ImageVector
    @Composable get() = MonitorActivityDefinition.asImageVector()
