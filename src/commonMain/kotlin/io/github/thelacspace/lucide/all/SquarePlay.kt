package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquarePlay") { strokeWidth ->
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
                moveTo(9f, 9.003f)
                arcToRelative(1f, 1f, 0f, false, true, 1.517f, -.859f)
                lineToRelative(4.997f, 2.997f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.718f)
                lineToRelative(-4.997f, 2.997f)
                arcTo(1f, 1f, 0f, false, true, 9f, 14.996f)
                close()
            }
}

public val LucideIcons.All.SquarePlayDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquarePlay: ImageVector
    @Composable get() = SquarePlayDefinition.asImageVector()


@Deprecated("Renamed to SquarePlay. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePlayDefinition", "io.github.thelacspace.lucide.all.SquarePlayDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PlaySquareDefinition: LucideIconDefinition
    get() = SquarePlayDefinition

@Deprecated("Renamed to SquarePlay. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePlay", "io.github.thelacspace.lucide.all.SquarePlay"), DeprecationLevel.WARNING)
public val LucideIcons.All.PlaySquare: ImageVector
    @Composable get() = SquarePlay
