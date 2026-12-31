package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquarePower") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 7f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.998f, 9.003f)
                arcToRelative(5f, 5f, 0f, true, false, 8f, -.005f)
            }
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
}

public val LucideIcons.All.SquarePowerDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquarePower: ImageVector
    @Composable get() = SquarePowerDefinition.asImageVector()


@Deprecated("Renamed to SquarePower. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePowerDefinition", "io.github.thelacspace.lucide.all.SquarePowerDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PowerSquareDefinition: LucideIconDefinition
    get() = SquarePowerDefinition

@Deprecated("Renamed to SquarePower. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePower", "io.github.thelacspace.lucide.all.SquarePower"), DeprecationLevel.WARNING)
public val LucideIcons.All.PowerSquare: ImageVector
    @Composable get() = SquarePower
