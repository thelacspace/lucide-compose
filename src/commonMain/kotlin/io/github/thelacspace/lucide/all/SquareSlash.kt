package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareSlash") { strokeWidth ->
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
                moveTo(9f, 15f)
                lineTo(15f, 9f)
            }
}

public val LucideIcons.All.SquareSlashDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareSlash: ImageVector
    @Composable get() = SquareSlashDefinition.asImageVector()


@Deprecated("Renamed to SquareSlash. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareSlashDefinition", "io.github.thelacspace.lucide.all.SquareSlashDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SlashSquareDefinition: LucideIconDefinition
    get() = SquareSlashDefinition

@Deprecated("Renamed to SquareSlash. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareSlash", "io.github.thelacspace.lucide.all.SquareSlash"), DeprecationLevel.WARNING)
public val LucideIcons.All.SlashSquare: ImageVector
    @Composable get() = SquareSlash
