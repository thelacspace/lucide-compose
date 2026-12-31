package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareUser") { strokeWidth ->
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
                moveTo(9.0f, 10.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 21f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
            }
}

public val LucideIcons.All.SquareUserDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareUser: ImageVector
    @Composable get() = SquareUserDefinition.asImageVector()


@Deprecated("Renamed to SquareUser. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareUserDefinition", "io.github.thelacspace.lucide.all.SquareUserDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UserSquareDefinition: LucideIconDefinition
    get() = SquareUserDefinition

@Deprecated("Renamed to SquareUser. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareUser", "io.github.thelacspace.lucide.all.SquareUser"), DeprecationLevel.WARNING)
public val LucideIcons.All.UserSquare: ImageVector
    @Composable get() = SquareUser
