package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Nut") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(16.847f, 5.847f)
                lineTo(20f, 9f)
                arcToRelative(7.23f, 7.23f, 0f, false, true, 1.551f, 7.516f)
                curveTo(21.241f, 17.352f, 21f, 17.932f, 21f, 19f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.069f, 0f, -1.648f, .242f, -2.485f, .552f)
                arcTo(7.2f, 7.2f, 0f, false, true, 9.002f, 20f)
                lineToRelative(-3.155f, -3.153f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.21f, 5.43f)
                curveToRelative(-1.71f, .69f, -5.07f, 1.07f, -6.71f, 1.07f)
                curveToRelative(.46f, 1.38f, .91f, 2.74f, .61f, 4.88f)
                arcToRelative(.88f, .88f, 0f, false, true, -.73f, .74f)
                curveToRelative(-1.78f, .28f, -3.54f, -.17f, -4.88f, -.62f)
                curveToRelative(0f, 1.64f, -.38f, 5f, -1.07f, 6.71f)
                curveToRelative(-.21f, .52f, -.82f, .55f, -1.17f, .12f)
                arcTo(10f, 10f, 0f, false, true, 18.33f, 4.26f)
                curveToRelative(.43f, .35f, .4f, .97f, -.12f, 1.17f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.93f, 4.93f)
                lineTo(3f, 3f)
                arcToRelative(.7f, .7f, 0f, false, true, 0f, -1f)
            }
}

public val LucideIcons.All.NutDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Nut: ImageVector
    @Composable get() = NutDefinition.asImageVector()
