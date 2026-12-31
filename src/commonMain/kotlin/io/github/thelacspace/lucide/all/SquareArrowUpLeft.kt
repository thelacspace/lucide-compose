package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowUpLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 15f)
                lineTo(9f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 15f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
            }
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
}

public val LucideIcons.All.SquareArrowUpLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowUpLeft: ImageVector
    @Composable get() = SquareArrowUpLeftDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowUpLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowUpLeftDefinition", "io.github.thelacspace.lucide.all.SquareArrowUpLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowUpLeftSquareDefinition: LucideIconDefinition
    get() = SquareArrowUpLeftDefinition

@Deprecated("Renamed to SquareArrowUpLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowUpLeft", "io.github.thelacspace.lucide.all.SquareArrowUpLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowUpLeftSquare: ImageVector
    @Composable get() = SquareArrowUpLeft
