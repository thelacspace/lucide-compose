package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareArrowUp") { strokeWidth ->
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
                moveToRelative(16f, 12f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                verticalLineTo(8f)
            }
}

public val LucideIcons.All.SquareArrowUpDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareArrowUp: ImageVector
    @Composable get() = SquareArrowUpDefinition.asImageVector()


@Deprecated("Renamed to SquareArrowUp", ReplaceWith("SquareArrowUpDefinition", "io.github.thelacspace.lucide.all.SquareArrowUpDefinition"))
public val LucideIcons.All.ArrowUpSquareDefinition: LucideIconDefinition
    get() = SquareArrowUpDefinition

@Deprecated("Renamed to SquareArrowUp", ReplaceWith("SquareArrowUp", "io.github.thelacspace.lucide.all.SquareArrowUp"))
public val LucideIcons.All.ArrowUpSquare: ImageVector
    @Composable get() = SquareArrowUp
