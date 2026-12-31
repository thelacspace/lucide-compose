package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareUserRound") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(18f, 21f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 11.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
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

public val LucideIcons.All.SquareUserRoundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareUserRound: ImageVector
    @Composable get() = SquareUserRoundDefinition.asImageVector()


@Deprecated("Renamed to SquareUserRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareUserRoundDefinition", "io.github.thelacspace.lucide.all.SquareUserRoundDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UserSquare2Definition: LucideIconDefinition
    get() = SquareUserRoundDefinition

@Deprecated("Renamed to SquareUserRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareUserRound", "io.github.thelacspace.lucide.all.SquareUserRound"), DeprecationLevel.WARNING)
public val LucideIcons.All.UserSquare2: ImageVector
    @Composable get() = SquareUserRound
