package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonWalkingCane") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12f, 21f)
                lineToRelative(-1.796f, -5.069f)
                arcToRelative(2f, 2f, 0f, false, false, -.693f, -.937f)
                lineToRelative(-1.56f, -1.16f)
                arcToRelative(1f, 1f, 0f, false, true, -.4f, -.893f)
                lineTo(8f, 8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21f, 21f)
                lineToRelative(-6f, -9f)
                horizontalLineToRelative(-1.392f)
                arcToRelative(2f, 2f, 0f, false, true, -1.696f, -.94f)
                lineToRelative(-1.325f, -2.12f)
                arcTo(2f, 2f, 0f, false, false, 8.893f, 8f)
                horizontalLineTo(7.385f)
                arcToRelative(2f, 2f, 0f, false, false, -.743f, .143f)
                lineToRelative(-1.436f, .575f)
                arcToRelative(2f, 2f, 0f, false, false, -1.046f, .962f)
                lineTo(3f, 12f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(3f, 21f)
                lineToRelative(2.035f, -1.645f)
                arcToRelative(2f, 2f, 0f, false, false, .696f, -1.122f)
                lineToRelative(.384f, -1.733f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonWalkingCaneDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonWalkingCane: ImageVector
    @Composable get() = PersonWalkingCaneDefinition.asImageVector()
