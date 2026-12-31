package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareChevronLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.0f, 3.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(14f, 16f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.SquareChevronLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareChevronLeft: ImageVector
    @Composable get() = SquareChevronLeftDefinition.asImageVector()


@Deprecated("Renamed to SquareChevronLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronLeftDefinition", "io.github.thelacspace.lucide.all.SquareChevronLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronLeftSquareDefinition: LucideIconDefinition
    get() = SquareChevronLeftDefinition

@Deprecated("Renamed to SquareChevronLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronLeft", "io.github.thelacspace.lucide.all.SquareChevronLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronLeftSquare: ImageVector
    @Composable get() = SquareChevronLeft
