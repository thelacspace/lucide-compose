package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleArrowUpRightExit") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                arcTo(10f, 10f, 0f, true, true, 12f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 2f)
                lineTo(12f, 12f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
            }
}

public val LucideIcons.All.CircleArrowUpRightExitDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleArrowUpRightExit: ImageVector
    @Composable get() = CircleArrowUpRightExitDefinition.asImageVector()


@Deprecated("Renamed to CircleArrowUpRightExit", ReplaceWith("CircleArrowUpRightExitDefinition", "io.github.thelacspace.lucide.all.CircleArrowUpRightExitDefinition"))
public val LucideIcons.All.ArrowUpRightFromCircleDefinition: LucideIconDefinition
    get() = CircleArrowUpRightExitDefinition

@Deprecated("Renamed to CircleArrowUpRightExit", ReplaceWith("CircleArrowUpRightExit", "io.github.thelacspace.lucide.all.CircleArrowUpRightExit"))
public val LucideIcons.All.ArrowUpRightFromCircle: ImageVector
    @Composable get() = CircleArrowUpRightExit


@Deprecated("Renamed to CircleArrowUpRightExit", ReplaceWith("CircleArrowUpRightExitDefinition", "io.github.thelacspace.lucide.all.CircleArrowUpRightExitDefinition"))
public val LucideIcons.All.CircleArrowOutUpRightDefinition: LucideIconDefinition
    get() = CircleArrowUpRightExitDefinition

@Deprecated("Renamed to CircleArrowUpRightExit", ReplaceWith("CircleArrowUpRightExit", "io.github.thelacspace.lucide.all.CircleArrowUpRightExit"))
public val LucideIcons.All.CircleArrowOutUpRight: ImageVector
    @Composable get() = CircleArrowUpRightExit
