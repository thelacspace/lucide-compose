package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HammerBallPeen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(13f, 14f)
                lineToRelative(-3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 15f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21.5f, 11.5f)
                lineToRelative(-2.207f, -2.207f)
                arcTo(1f, 1f, 0f, false, true, 19f, 8.586f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-.586f)
                arcToRelative(1f, 1f, 0f, false, true, -.707f, -.293f)
                lineToRelative(-1.086f, -1.086f)
                arcToRelative(1f, 1f, 0f, true, false, -3f, 3f)
                lineToRelative(1.086f, 1.086f)
                arcToRelative(1f, 1f, 0f, false, true, .293f, .707f)
                verticalLineToRelative(2.172f)
                arcToRelative(1f, 1f, 0f, false, true, -.293f, .707f)
                lineToRelative(-8.086f, 8.086f)
                arcToRelative(1f, 1f, 0f, false, false, 3f, 3.002f)
                lineToRelative(9.027f, -9.028f)
                arcToRelative(1.205f, 1.205f, 0f, false, true, 1.704f, 0f)
                lineTo(18.5f, 14.5f)
            }
}

public val LucideIcons.All.HammerBallPeenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HammerBallPeen: ImageVector
    @Composable get() = HammerBallPeenDefinition.asImageVector()
