package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("RectangleHorizontalPlay") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15.033f, 11.44f)
                arcToRelative(.65f, .65f, 0f, false, true, 0f, 1.12f)
                lineToRelative(-4.065f, 2.352f)
                arcToRelative(.65f, .65f, 0f, false, true, -.968f, -.56f)
                verticalLineTo(9.648f)
                arcToRelative(.65f, .65f, 0f, false, true, .967f, -.56f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 5.0f)
                horizontalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.RectangleHorizontalPlayDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.RectangleHorizontalPlay: ImageVector
    @Composable get() = RectangleHorizontalPlayDefinition.asImageVector()


@Deprecated("Renamed to RectangleHorizontalPlay. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("RectangleHorizontalPlayDefinition", "io.github.thelacspace.lucide.all.RectangleHorizontalPlayDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.RectangleLandscapePlayDefinition: LucideIconDefinition
    get() = RectangleHorizontalPlayDefinition

@Deprecated("Renamed to RectangleHorizontalPlay. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("RectangleHorizontalPlay", "io.github.thelacspace.lucide.all.RectangleHorizontalPlay"), DeprecationLevel.WARNING)
public val LucideIcons.All.RectangleLandscapePlay: ImageVector
    @Composable get() = RectangleHorizontalPlay
