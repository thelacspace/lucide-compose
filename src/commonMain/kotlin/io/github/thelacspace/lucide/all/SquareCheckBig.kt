package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareCheckBig") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 10.656f)
                verticalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(12.344f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 11f)
                lineToRelative(3f, 3f)
                lineTo(22f, 4f)
            }
}

public val LucideIcons.All.SquareCheckBigDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareCheckBig: ImageVector
    @Composable get() = SquareCheckBigDefinition.asImageVector()


@Deprecated("Renamed to SquareCheckBig. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareCheckBigDefinition", "io.github.thelacspace.lucide.all.SquareCheckBigDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CheckSquareDefinition: LucideIconDefinition
    get() = SquareCheckBigDefinition

@Deprecated("Renamed to SquareCheckBig. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareCheckBig", "io.github.thelacspace.lucide.all.SquareCheckBig"), DeprecationLevel.WARNING)
public val LucideIcons.All.CheckSquare: ImageVector
    @Composable get() = SquareCheckBig
