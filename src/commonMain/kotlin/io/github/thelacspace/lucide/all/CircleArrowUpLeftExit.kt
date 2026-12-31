package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleArrowUpLeftExit") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 8f)
                verticalLineTo(2f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(10f, 10f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                arcTo(10f, 10f, 0f, true, true, 2f, 12f)
            }
}

public val LucideIcons.All.CircleArrowUpLeftExitDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleArrowUpLeftExit: ImageVector
    @Composable get() = CircleArrowUpLeftExitDefinition.asImageVector()


@Deprecated("Renamed to CircleArrowUpLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowUpLeftExitDefinition", "io.github.thelacspace.lucide.all.CircleArrowUpLeftExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowUpLeftFromCircleDefinition: LucideIconDefinition
    get() = CircleArrowUpLeftExitDefinition

@Deprecated("Renamed to CircleArrowUpLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowUpLeftExit", "io.github.thelacspace.lucide.all.CircleArrowUpLeftExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowUpLeftFromCircle: ImageVector
    @Composable get() = CircleArrowUpLeftExit


@Deprecated("Renamed to CircleArrowUpLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowUpLeftExitDefinition", "io.github.thelacspace.lucide.all.CircleArrowUpLeftExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleArrowOutUpLeftDefinition: LucideIconDefinition
    get() = CircleArrowUpLeftExitDefinition

@Deprecated("Renamed to CircleArrowUpLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowUpLeftExit", "io.github.thelacspace.lucide.all.CircleArrowUpLeftExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleArrowOutUpLeft: ImageVector
    @Composable get() = CircleArrowUpLeftExit
