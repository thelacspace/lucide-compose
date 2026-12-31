package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareChevronDown") { strokeWidth ->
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
                moveToRelative(16f, 10f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
            }
}

public val LucideIcons.All.SquareChevronDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareChevronDown: ImageVector
    @Composable get() = SquareChevronDownDefinition.asImageVector()


@Deprecated("Renamed to SquareChevronDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronDownDefinition", "io.github.thelacspace.lucide.all.SquareChevronDownDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronDownSquareDefinition: LucideIconDefinition
    get() = SquareChevronDownDefinition

@Deprecated("Renamed to SquareChevronDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronDown", "io.github.thelacspace.lucide.all.SquareChevronDown"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronDownSquare: ImageVector
    @Composable get() = SquareChevronDown
