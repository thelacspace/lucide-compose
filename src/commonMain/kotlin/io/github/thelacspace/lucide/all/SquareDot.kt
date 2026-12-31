package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareDot") { strokeWidth ->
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
                moveTo(11.0f, 12.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.SquareDotDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareDot: ImageVector
    @Composable get() = SquareDotDefinition.asImageVector()


@Deprecated("Renamed to SquareDot. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareDotDefinition", "io.github.thelacspace.lucide.all.SquareDotDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.DotSquareDefinition: LucideIconDefinition
    get() = SquareDotDefinition

@Deprecated("Renamed to SquareDot. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareDot", "io.github.thelacspace.lucide.all.SquareDot"), DeprecationLevel.WARNING)
public val LucideIcons.All.DotSquare: ImageVector
    @Composable get() = SquareDot
