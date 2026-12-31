package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowLeft") { strokeWidth ->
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
                moveToRelative(12f, 8f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 12f)
                horizontalLineTo(8f)
            }
}

public val LucideIcons.All.SquareArrowLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowLeft: ImageVector
    @Composable get() = SquareArrowLeftDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowLeftDefinition", "io.github.thelacspace.lucide.all.SquareArrowLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowLeftSquareDefinition: LucideIconDefinition
    get() = SquareArrowLeftDefinition

@Deprecated("Renamed to SquareArrowLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareArrowLeft", "io.github.thelacspace.lucide.all.SquareArrowLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowLeftSquare: ImageVector
    @Composable get() = SquareArrowLeft
