package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareX") { strokeWidth ->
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
                moveToRelative(15f, 9f)
                lineToRelative(-6f, 6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 9f)
                lineToRelative(6f, 6f)
            }
}

public val LucideIcons.All.SquareXDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareX: ImageVector
    @Composable get() = SquareXDefinition.asImageVector()


@Deprecated("Renamed to SquareX. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareXDefinition", "io.github.thelacspace.lucide.all.SquareXDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.XSquareDefinition: LucideIconDefinition
    get() = SquareXDefinition

@Deprecated("Renamed to SquareX. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareX", "io.github.thelacspace.lucide.all.SquareX"), DeprecationLevel.WARNING)
public val LucideIcons.All.XSquare: ImageVector
    @Composable get() = SquareX
