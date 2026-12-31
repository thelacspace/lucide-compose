package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquarePercent") { strokeWidth ->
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
                moveTo(9f, 9f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 15f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.SquarePercentDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquarePercent: ImageVector
    @Composable get() = SquarePercentDefinition.asImageVector()


@Deprecated("Renamed to SquarePercent. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePercentDefinition", "io.github.thelacspace.lucide.all.SquarePercentDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PercentSquareDefinition: LucideIconDefinition
    get() = SquarePercentDefinition

@Deprecated("Renamed to SquarePercent. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePercent", "io.github.thelacspace.lucide.all.SquarePercent"), DeprecationLevel.WARNING)
public val LucideIcons.All.PercentSquare: ImageVector
    @Composable get() = SquarePercent
