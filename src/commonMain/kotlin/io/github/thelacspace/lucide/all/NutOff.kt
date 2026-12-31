package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("NutOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.868f, 11.868f)
                arcToRelative(.88f, .88f, 0f, false, true, -.488f, .252f)
                curveToRelative(-1.78f, .28f, -3.54f, -.17f, -4.88f, -.62f)
                curveToRelative(0f, 1.272f, -.229f, 3.578f, -.653f, 5.347f)
                arcToRelative(10f, 10f, 0f, false, true, -.417f, 1.363f)
                curveToRelative(-.21f, .52f, -.82f, .55f, -1.17f, .12f)
                arcToRelative(10f, 10f, 0f, false, true, .677f, -13.393f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.14f, 6.485f)
                arcToRelative(27.4f, 27.4f, 0f, false, false, 4.707f, -.638f)
                lineTo(20f, 9f)
                arcToRelative(7.23f, 7.23f, 0f, false, true, 1.706f, 7.05f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.707f, 20.707f)
                arcTo(1f, 1f, 0f, false, true, 20f, 21f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.069f, 0f, -1.648f, .242f, -2.485f, .552f)
                arcTo(7.2f, 7.2f, 0f, false, true, 9.002f, 20f)
                lineToRelative(-3.155f, -3.153f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.356f, 2.7f)
                arcToRelative(10f, 10f, 0f, false, true, 9.974f, 1.56f)
                curveToRelative(.43f, .35f, .4f, .97f, -.12f, 1.17f)
                arcToRelative(10f, 10f, 0f, false, true, -1.363f, .417f)
            }
}

public val LucideIcons.All.NutOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.NutOff: ImageVector
    @Composable get() = NutOffDefinition.asImageVector()
