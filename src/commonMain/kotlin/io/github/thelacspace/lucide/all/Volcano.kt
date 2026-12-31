package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Volcano") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 5f)
                verticalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -2.83f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 22f)
                curveToRelative(1.817f, -2.18f, 3.378f, -4.49f, 4.551f, -7f)
                arcToRelative(24.6f, 24.6f, 0f, false, false, 1.794f, -5.316f)
                arcToRelative(.856f, .856f, 0f, false, true, 1.26f, -.566f)
                lineToRelative(.88f, .472f)
                arcToRelative(3f, 3f, 0f, false, false, 3.03f, 0f)
                lineToRelative(.878f, -.47f)
                arcToRelative(.856f, .856f, 0f, false, true, 1.261f, .565f)
                arcTo(25f, 25f, 0f, false, false, 17.942f, 16f)
                curveToRelative(1.104f, 2.127f, 2.485f, 4.112f, 4.058f, 6f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.551f, 15f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.942f)
            }
}

public val LucideIcons.All.VolcanoDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Volcano: ImageVector
    @Composable get() = VolcanoDefinition.asImageVector()
