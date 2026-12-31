package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Sunset") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 9f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(15f, 6f)
                lineToRelative(-3f, 3f)
                lineToRelative(-3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 17f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(19.07f, 9.93f)
                lineToRelative(-1.41f, 1.41f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 17f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 17f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 21f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(4.93f, 9.93f)
                lineToRelative(1.41f, 1.41f)
            }
}

public val LucideIcons.All.SunsetDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Sunset: ImageVector
    @Composable get() = SunsetDefinition.asImageVector()
