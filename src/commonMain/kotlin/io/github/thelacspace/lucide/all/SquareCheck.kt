package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareCheck") { strokeWidth ->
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
                moveToRelative(16f, 9f)
                lineToRelative(-5.5f, 5.5f)
                lineTo(8f, 12f)
            }
}

public val LucideIcons.All.SquareCheckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareCheck: ImageVector
    @Composable get() = SquareCheckDefinition.asImageVector()


@Deprecated("Renamed to SquareCheck. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareCheckDefinition", "io.github.thelacspace.lucide.all.SquareCheckDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CheckSquare2Definition: LucideIconDefinition
    get() = SquareCheckDefinition

@Deprecated("Renamed to SquareCheck. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareCheck", "io.github.thelacspace.lucide.all.SquareCheck"), DeprecationLevel.WARNING)
public val LucideIcons.All.CheckSquare2: ImageVector
    @Composable get() = SquareCheck
