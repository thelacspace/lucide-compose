package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Radar") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19.07f, 4.93f)
                arcTo(10f, 10f, 0f, false, false, 6.99f, 3.34f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 6f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.29f, 9.62f)
                arcToRelative(10f, 10f, 0f, true, false, 19.02f, -1.27f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.24f, 7.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.01f, 8.91f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 18f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.99f, 11.66f)
                arcToRelative(6f, 6f, 0f, false, true, -2.22f, 5.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 12.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.41f, 10.59f)
                lineToRelative(5.66f, -5.66f)
            }
}

public val LucideIcons.All.RadarDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Radar: ImageVector
    @Composable get() = RadarDefinition.asImageVector()
