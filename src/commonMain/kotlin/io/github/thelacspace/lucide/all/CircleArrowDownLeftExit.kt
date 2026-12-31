package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleArrowDownLeftExit") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 22f)
                lineToRelative(10f, -10f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 22f)
                horizontalLineTo(2f)
                verticalLineToRelative(-6f)
            }
}

public val LucideIcons.All.CircleArrowDownLeftExitDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleArrowDownLeftExit: ImageVector
    @Composable get() = CircleArrowDownLeftExitDefinition.asImageVector()


@Deprecated("Renamed to CircleArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowDownLeftExitDefinition", "io.github.thelacspace.lucide.all.CircleArrowDownLeftExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownLeftFromCircleDefinition: LucideIconDefinition
    get() = CircleArrowDownLeftExitDefinition

@Deprecated("Renamed to CircleArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowDownLeftExit", "io.github.thelacspace.lucide.all.CircleArrowDownLeftExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownLeftFromCircle: ImageVector
    @Composable get() = CircleArrowDownLeftExit


@Deprecated("Renamed to CircleArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowDownLeftExitDefinition", "io.github.thelacspace.lucide.all.CircleArrowDownLeftExitDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleArrowOutDownLeftDefinition: LucideIconDefinition
    get() = CircleArrowDownLeftExitDefinition

@Deprecated("Renamed to CircleArrowDownLeftExit. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowDownLeftExit", "io.github.thelacspace.lucide.all.CircleArrowDownLeftExit"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleArrowOutDownLeft: ImageVector
    @Composable get() = CircleArrowDownLeftExit
