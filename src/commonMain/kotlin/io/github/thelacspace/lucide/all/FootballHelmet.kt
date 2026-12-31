package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FootballHelmet") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 13f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6.577f)
                curveToRelative(.632f, 0f, 1.107f, -.582f, .906f, -1.181f)
                arcTo(10f, 10f, 0f, true, false, 4.797f, 18.936f)
                arcTo(3.63f, 3.63f, 0f, false, false, 11f, 16.368f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 14f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 18f)
                horizontalLineTo(10.7f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 14f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.FootballHelmetDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FootballHelmet: ImageVector
    @Composable get() = FootballHelmetDefinition.asImageVector()
