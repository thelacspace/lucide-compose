package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Leather") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17.924f, 4.852f)
                arcToRelative(3f, 3f, 0f, false, true, -3.756f, -1.87f)
                curveTo(13.987f, 2.46f, 13.554f, 2f, 13.002f, 2f)
                horizontalLineToRelative(-2.004f)
                curveToRelative(-.552f, 0f, -.985f, .46f, -1.166f, .982f)
                arcToRelative(3f, 3f, 0f, false, true, -3.755f, 1.871f)
                curveToRelative(-.642f, -.21f, -1.463f, -.082f, -1.764f, .522f)
                lineToRelative(-.63f, 1.26f)
                curveToRelative(-.246f, .494f, -.038f, 1.087f, .396f, 1.427f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 7.875f)
                curveToRelative(-.434f, .34f, -.642f, .934f, -.396f, 1.427f)
                lineToRelative(.799f, 1.598f)
                curveToRelative(.309f, .618f, 1.152f, .74f, 1.774f, .438f)
                arcToRelative(4f, 4f, 0f, false, true, 5.584f, 2.479f)
                arcToRelative(.17f, .17f, 0f, false, false, .319f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 5.586f, -2.479f)
                curveToRelative(.621f, .303f, 1.464f, .181f, 1.773f, -.437f)
                lineToRelative(.8f, -1.598f)
                curveToRelative(.246f, -.493f, .038f, -1.087f, -.397f, -1.427f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -7.877f)
                curveToRelative(.435f, -.34f, .643f, -.934f, .396f, -1.428f)
                lineToRelative(-.63f, -1.259f)
                curveToRelative(-.301f, -.603f, -1.122f, -.731f, -1.763f, -.522f)
            }
}

public val LucideIcons.All.LeatherDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Leather: ImageVector
    @Composable get() = LeatherDefinition.asImageVector()
