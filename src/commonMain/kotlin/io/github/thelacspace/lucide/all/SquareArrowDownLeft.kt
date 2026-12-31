package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowDownLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 15f)
                horizontalLineTo(9f)
                lineToRelative(6f, -6f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 15f)
                verticalLineTo(9f)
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

public val LucideIcons.All.SquareArrowDownLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowDownLeft: ImageVector
    @Composable get() = SquareArrowDownLeftDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowDownLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownLeftDefinition", "io.github.thelacspace.lucide.all.SquareArrowDownLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownLeftSquareDefinition: LucideIconDefinition
    get() = SquareArrowDownLeftDefinition

@Deprecated("Renamed to SquareArrowDownLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowDownLeft", "io.github.thelacspace.lucide.all.SquareArrowDownLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownLeftSquare: ImageVector
    @Composable get() = SquareArrowDownLeft
