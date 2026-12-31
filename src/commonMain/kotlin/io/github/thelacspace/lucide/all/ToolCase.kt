package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ToolCase") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 15f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14.5f, 4.058f)
                lineToRelative(.571f, -1.429f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, -.558f)
                lineToRelative(5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, .549f, .534f)
                arcToRelative(.88f, .88f, 0f, false, true, .01f, .765f)
                lineToRelative(-2.332f, 5.83f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.634f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -.186f, -.34f)
                lineToRelative(-1.17f, -1.757f)
                lineToRelative(1.31f, -1.656f)
                arcToRelative(2f, 2f, 0f, false, false, -2.109f, -3.165f)
                lineToRelative(-2.032f, .57f)
                lineToRelative(-1.17f, -1.758f)
                arcToRelative(2f, 2f, 0f, false, false, -3.664f, 1.028f)
                lineToRelative(-.086f, 2.11f)
                lineToRelative(-2.032f, .568f)
                arcToRelative(2f, 2f, 0f, false, false, -.155f, 3.8f)
                lineToRelative(1.617f, .6f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 12.006f)
                arcTo(1f, 1f, 0f, false, true, 4.994f, 11f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
}

public val LucideIcons.All.ToolCaseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ToolCase: ImageVector
    @Composable get() = ToolCaseDefinition.asImageVector()
