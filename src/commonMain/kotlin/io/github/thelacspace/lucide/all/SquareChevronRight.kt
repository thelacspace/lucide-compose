package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareChevronRight") { strokeWidth ->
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
                moveToRelative(10f, 8f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
            }
}

public val LucideIcons.All.SquareChevronRightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareChevronRight: ImageVector
    @Composable get() = SquareChevronRightDefinition.asImageVector()


@Deprecated("Renamed to SquareChevronRight. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronRightDefinition", "io.github.thelacspace.lucide.all.SquareChevronRightDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronRightSquareDefinition: LucideIconDefinition
    get() = SquareChevronRightDefinition

@Deprecated("Renamed to SquareChevronRight. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronRight", "io.github.thelacspace.lucide.all.SquareChevronRight"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronRightSquare: ImageVector
    @Composable get() = SquareChevronRight
