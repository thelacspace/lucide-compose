package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareScissors") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(17f, 17f)
                lineToRelative(-2.18f, -2.18f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.56f, 14.44f)
                lineTo(17f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.56f, 9.56f)
                lineTo(12f, 12f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3.0f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3.0f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3.0f, 0f)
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

public val LucideIcons.All.SquareScissorsDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareScissors: ImageVector
    @Composable get() = SquareScissorsDefinition.asImageVector()


@Deprecated("Renamed to SquareScissors. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareScissorsDefinition", "io.github.thelacspace.lucide.all.SquareScissorsDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ScissorsSquareDefinition: LucideIconDefinition
    get() = SquareScissorsDefinition

@Deprecated("Renamed to SquareScissors. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareScissors", "io.github.thelacspace.lucide.all.SquareScissors"), DeprecationLevel.WARNING)
public val LucideIcons.All.ScissorsSquare: ImageVector
    @Composable get() = SquareScissors
