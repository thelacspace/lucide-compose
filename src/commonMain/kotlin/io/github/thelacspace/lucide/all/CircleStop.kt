package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleStop") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 9.0f)
                horizontalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.CircleStopDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleStop: ImageVector
    @Composable get() = CircleStopDefinition.asImageVector()


@Deprecated("Renamed to CircleStop. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleStopDefinition", "io.github.thelacspace.lucide.all.CircleStopDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.StopCircleDefinition: LucideIconDefinition
    get() = CircleStopDefinition

@Deprecated("Renamed to CircleStop. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleStop", "io.github.thelacspace.lucide.all.CircleStop"), DeprecationLevel.WARNING)
public val LucideIcons.All.StopCircle: ImageVector
    @Composable get() = CircleStop
