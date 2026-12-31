package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareAsterisk") { strokeWidth ->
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
                moveTo(12f, 8f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8.5f, 14f)
                lineToRelative(7f, -4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8.5f, 10f)
                lineToRelative(7f, 4f)
            }
}

public val LucideIcons.All.SquareAsteriskDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareAsterisk: ImageVector
    @Composable get() = SquareAsteriskDefinition.asImageVector()


@Deprecated("Renamed to SquareAsterisk. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAsteriskDefinition", "io.github.thelacspace.lucide.all.SquareAsteriskDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AsteriskSquareDefinition: LucideIconDefinition
    get() = SquareAsteriskDefinition

@Deprecated("Renamed to SquareAsterisk. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAsterisk", "io.github.thelacspace.lucide.all.SquareAsterisk"), DeprecationLevel.WARNING)
public val LucideIcons.All.AsteriskSquare: ImageVector
    @Composable get() = SquareAsterisk
