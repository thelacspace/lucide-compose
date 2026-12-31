package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GlobeClock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15.5f, 15.758f)
                arcTo(14.5f, 14.5f, 0f, false, true, 12.001f, 22f)
                arcTo(10f, 10f, 0f, false, true, 9.5f, 2.316f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 5.5f)
                verticalLineToRelative(1.7f)
                lineToRelative(1f, .625f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                horizontalLineToRelative(7.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(21.678f, 14.5f)
                arcToRelative(10f, 10f, 0f, false, true, -9.677f, 7.5f)
                arcToRelative(14.48f, 14.48f, 0f, false, true, -4.009f, -10f)
                arcToRelative(16f, 16f, 0f, false, true, .307f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.0f, 7.0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, -10.0f, 0f)
            }
}

public val LucideIcons.All.GlobeClockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GlobeClock: ImageVector
    @Composable get() = GlobeClockDefinition.asImageVector()
