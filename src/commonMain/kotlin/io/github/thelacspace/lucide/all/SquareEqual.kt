package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareEqual") { strokeWidth ->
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
                moveTo(7f, 10f)
                horizontalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 14f)
                horizontalLineToRelative(10f)
            }
}

public val LucideIcons.All.SquareEqualDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareEqual: ImageVector
    @Composable get() = SquareEqualDefinition.asImageVector()


@Deprecated("Renamed to SquareEqual. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareEqualDefinition", "io.github.thelacspace.lucide.all.SquareEqualDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.EqualSquareDefinition: LucideIconDefinition
    get() = SquareEqualDefinition

@Deprecated("Renamed to SquareEqual. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareEqual", "io.github.thelacspace.lucide.all.SquareEqual"), DeprecationLevel.WARNING)
public val LucideIcons.All.EqualSquare: ImageVector
    @Composable get() = SquareEqual
