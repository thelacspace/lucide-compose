package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareLetterM") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(8f, 16.001f)
                verticalLineToRelative(-7.5f)
                arcToRelative(.5f, .5f, 0f, false, true, .9f, -.3f)
                lineToRelative(2.7f, 3.599f)
                arcToRelative(.5f, .5f, 0f, false, false, .8f, 0f)
                lineToRelative(2.7f, -3.6f)
                arcToRelative(.5f, .5f, 0f, false, true, .9f, .3f)
                verticalLineToRelative(7.501f)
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

public val LucideIcons.All.SquareLetterMDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareLetterM: ImageVector
    @Composable get() = SquareLetterMDefinition.asImageVector()


@Deprecated("Renamed to SquareLetterM. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterMDefinition", "io.github.thelacspace.lucide.all.SquareLetterMDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MSquareDefinition: LucideIconDefinition
    get() = SquareLetterMDefinition

@Deprecated("Renamed to SquareLetterM. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterM", "io.github.thelacspace.lucide.all.SquareLetterM"), DeprecationLevel.WARNING)
public val LucideIcons.All.MSquare: ImageVector
    @Composable get() = SquareLetterM


@Deprecated("Renamed to SquareLetterM. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterMDefinition", "io.github.thelacspace.lucide.all.SquareLetterMDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareMDefinition: LucideIconDefinition
    get() = SquareLetterMDefinition

@Deprecated("Renamed to SquareLetterM. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareLetterM", "io.github.thelacspace.lucide.all.SquareLetterM"), DeprecationLevel.WARNING)
public val LucideIcons.All.SquareM: ImageVector
    @Composable get() = SquareLetterM
