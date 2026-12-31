package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquarePen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 3f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-7f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.375f, 2.625f)
                arcToRelative(1f, 1f, 0f, false, true, 3f, 3f)
                lineToRelative(-9.013f, 9.014f)
                arcToRelative(2f, 2f, 0f, false, true, -.853f, .505f)
                lineToRelative(-2.873f, .84f)
                arcToRelative(.5f, .5f, 0f, false, true, -.62f, -.62f)
                lineToRelative(.84f, -2.873f)
                arcToRelative(2f, 2f, 0f, false, true, .506f, -.852f)
                close()
            }
}

public val LucideIcons.All.SquarePenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquarePen: ImageVector
    @Composable get() = SquarePenDefinition.asImageVector()


@Deprecated("Renamed to SquarePen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePenDefinition", "io.github.thelacspace.lucide.all.SquarePenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.EditDefinition: LucideIconDefinition
    get() = SquarePenDefinition

@Deprecated("Renamed to SquarePen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePen", "io.github.thelacspace.lucide.all.SquarePen"), DeprecationLevel.WARNING)
public val LucideIcons.All.Edit: ImageVector
    @Composable get() = SquarePen


@Deprecated("Renamed to SquarePen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePenDefinition", "io.github.thelacspace.lucide.all.SquarePenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PenBoxDefinition: LucideIconDefinition
    get() = SquarePenDefinition

@Deprecated("Renamed to SquarePen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePen", "io.github.thelacspace.lucide.all.SquarePen"), DeprecationLevel.WARNING)
public val LucideIcons.All.PenBox: ImageVector
    @Composable get() = SquarePen


@Deprecated("Renamed to SquarePen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePenDefinition", "io.github.thelacspace.lucide.all.SquarePenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PenSquareDefinition: LucideIconDefinition
    get() = SquarePenDefinition

@Deprecated("Renamed to SquarePen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquarePen", "io.github.thelacspace.lucide.all.SquarePen"), DeprecationLevel.WARNING)
public val LucideIcons.All.PenSquare: ImageVector
    @Composable get() = SquarePen
