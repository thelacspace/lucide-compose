package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareSigma") { strokeWidth ->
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
                moveTo(15f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -.999f, -1f)
                horizontalLineTo(9.499f)
                arcToRelative(.5f, .5f, 0f, false, false, -.416f, .777f)
                lineToRelative(1.774f, 2.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.107f)
                lineToRelative(-1.774f, 2.67f)
                arcToRelative(.5f, .5f, 0f, false, false, .416f, .776f)
                horizontalLineToRelative(4.602f)
                arcToRelative(.9f, .9f, 0f, false, false, .9f, -.9f)
            }
}

public val LucideIcons.All.SquareSigmaDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareSigma: ImageVector
    @Composable get() = SquareSigmaDefinition.asImageVector()


@Deprecated("Renamed to SquareSigma. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareSigmaDefinition", "io.github.thelacspace.lucide.all.SquareSigmaDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SigmaSquareDefinition: LucideIconDefinition
    get() = SquareSigmaDefinition

@Deprecated("Renamed to SquareSigma. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareSigma", "io.github.thelacspace.lucide.all.SquareSigma"), DeprecationLevel.WARNING)
public val LucideIcons.All.SigmaSquare: ImageVector
    @Composable get() = SquareSigma
