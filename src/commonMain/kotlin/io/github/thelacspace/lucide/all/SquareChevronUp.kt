package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareChevronUp") { strokeWidth ->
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
                moveToRelative(8f, 14f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
            }
}

public val LucideIcons.All.SquareChevronUpDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareChevronUp: ImageVector
    @Composable get() = SquareChevronUpDefinition.asImageVector()


@Deprecated("Renamed to SquareChevronUp. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronUpDefinition", "io.github.thelacspace.lucide.all.SquareChevronUpDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronUpSquareDefinition: LucideIconDefinition
    get() = SquareChevronUpDefinition

@Deprecated("Renamed to SquareChevronUp. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareChevronUp", "io.github.thelacspace.lucide.all.SquareChevronUp"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronUpSquare: ImageVector
    @Composable get() = SquareChevronUp
