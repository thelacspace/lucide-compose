package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareAxisVertical") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 3f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 3f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(3f)
            }
}

public val LucideIcons.All.SquareAxisVerticalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareAxisVertical: ImageVector
    @Composable get() = SquareAxisVerticalDefinition.asImageVector()


@Deprecated("Renamed to SquareAxisVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisVerticalDefinition", "io.github.thelacspace.lucide.all.SquareAxisVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SplitSquareHorizontalDefinition: LucideIconDefinition
    get() = SquareAxisVerticalDefinition

@Deprecated("Renamed to SquareAxisVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisVertical", "io.github.thelacspace.lucide.all.SquareAxisVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.SplitSquareHorizontal: ImageVector
    @Composable get() = SquareAxisVertical


@Deprecated("Renamed to SquareAxisVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisVerticalDefinition", "io.github.thelacspace.lucide.all.SquareAxisVerticalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareSplitHorizontalDefinition: LucideIconDefinition
    get() = SquareAxisVerticalDefinition

@Deprecated("Renamed to SquareAxisVertical. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareAxisVertical", "io.github.thelacspace.lucide.all.SquareAxisVertical"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareSplitHorizontal: ImageVector
    @Composable get() = SquareAxisVertical
