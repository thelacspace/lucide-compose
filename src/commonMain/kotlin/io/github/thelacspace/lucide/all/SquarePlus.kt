package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquarePlus") { strokeWidth ->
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
                moveTo(8f, 12f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(8f)
            }
}

public val LucideIcons.All.SquarePlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquarePlus: ImageVector
    @Composable get() = SquarePlusDefinition.asImageVector()


@Deprecated("Renamed to SquarePlus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePlusDefinition", "io.github.thelacspace.lucide.all.SquarePlusDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PlusSquareDefinition: LucideIconDefinition
    get() = SquarePlusDefinition

@Deprecated("Renamed to SquarePlus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePlus", "io.github.thelacspace.lucide.all.SquarePlus"), DeprecationLevel.WARNING)
public val LucideIcons.All.PlusSquare: ImageVector
    @Composable get() = SquarePlus
