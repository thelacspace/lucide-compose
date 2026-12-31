package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LeatherOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(18.014f, 12.357f)
                arcToRelative(5f, 5f, 0f, false, true, 1.907f, -4.296f)
                curveToRelative(.435f, -.34f, .643f, -.934f, .396f, -1.428f)
                lineToRelative(-.63f, -1.259f)
                curveToRelative(-.301f, -.603f, -1.122f, -.731f, -1.763f, -.522f)
                arcToRelative(3f, 3f, 0f, false, true, -3.756f, -1.87f)
                curveTo(13.987f, 2.46f, 13.554f, 2f, 13.002f, 2f)
                horizontalLineToRelative(-2.004f)
                curveToRelative(-.552f, 0f, -.985f, .46f, -1.166f, .982f)
                arcToRelative(3f, 3f, 0f, false, true, -.41f, .783f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.897f, 4.863f)
                arcToRelative(1f, 1f, 0f, false, false, -.584f, .512f)
                lineToRelative(-.63f, 1.26f)
                curveToRelative(-.246f, .494f, -.038f, 1.087f, .396f, 1.427f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 7.875f)
                curveToRelative(-.434f, .34f, -.642f, .934f, -.396f, 1.427f)
                lineToRelative(.799f, 1.598f)
                curveToRelative(.309f, .618f, 1.152f, .74f, 1.774f, .438f)
                arcToRelative(4f, 4f, 0f, false, true, 5.584f, 2.479f)
                arcToRelative(.17f, .17f, 0f, false, false, .319f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 5.586f, -2.479f)
                curveToRelative(.496f, .242f, 1.134f, .213f, 1.528f, -.124f)
            }
}

public val LucideIcons.All.LeatherOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LeatherOff: ImageVector
    @Composable get() = LeatherOffDefinition.asImageVector()
