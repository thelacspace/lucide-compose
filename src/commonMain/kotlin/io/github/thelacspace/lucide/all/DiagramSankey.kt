package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("DiagramSankey") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 12f)
                curveToRelative(-2.534f, 0f, -4.058f, -.492f, -5.093f, -1.08f)
                curveToRelative(-1.065f, -.606f, -1.823f, -1.425f, -2.736f, -2.52f)
                curveToRelative(-.85f, -1.02f, -1.97f, -2.472f, -3.557f, -3.557f)
                curveTo(7.914f, 3.68f, 5.814f, 3f, 3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(1.935f, 0f, 3.023f, .444f, 3.792f, .97f)
                curveToRelative(.881f, .602f, 1.512f, 1.4f, 2.537f, 2.63f)
                curveToRelative(.7f, .84f, 1.548f, 1.827f, 2.691f, 2.718f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 16f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(10f, 0f, 10f, -4f, 18f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                curveToRelative(-8f, 0f, -8f, 4f, -18f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-8.036f)
            }
}

public val LucideIcons.All.DiagramSankeyDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.DiagramSankey: ImageVector
    @Composable get() = DiagramSankeyDefinition.asImageVector()
