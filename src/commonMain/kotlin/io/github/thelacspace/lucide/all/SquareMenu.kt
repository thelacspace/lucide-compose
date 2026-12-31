package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareMenu") { strokeWidth ->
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
                moveTo(7f, 8f)
                horizontalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 12f)
                horizontalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 16f)
                horizontalLineToRelative(10f)
            }
}

public val LucideIcons.All.SquareMenuDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareMenu: ImageVector
    @Composable get() = SquareMenuDefinition.asImageVector()


@Deprecated("Renamed to SquareMenu. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareMenuDefinition", "io.github.thelacspace.lucide.all.SquareMenuDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MenuSquareDefinition: LucideIconDefinition
    get() = SquareMenuDefinition

@Deprecated("Renamed to SquareMenu. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareMenu", "io.github.thelacspace.lucide.all.SquareMenu"), DeprecationLevel.WARNING)
public val LucideIcons.All.MenuSquare: ImageVector
    @Composable get() = SquareMenu
