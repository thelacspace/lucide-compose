package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareMousePointer") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.034f, 12.681f)
                arcToRelative(.498f, .498f, 0f, false, true, .647f, -.647f)
                lineToRelative(9f, 3.5f)
                arcToRelative(.5f, .5f, 0f, false, true, -.033f, .943f)
                lineToRelative(-3.444f, 1.068f)
                arcToRelative(1f, 1f, 0f, false, false, -.66f, .66f)
                lineToRelative(-1.067f, 3.443f)
                arcToRelative(.5f, .5f, 0f, false, true, -.943f, .033f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 11f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(6f)
            }
}

public val LucideIcons.All.SquareMousePointerDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareMousePointer: ImageVector
    @Composable get() = SquareMousePointerDefinition.asImageVector()


@Deprecated("Renamed to SquareMousePointer. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareMousePointerDefinition", "io.github.thelacspace.lucide.all.SquareMousePointerDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.InspectDefinition: LucideIconDefinition
    get() = SquareMousePointerDefinition

@Deprecated("Renamed to SquareMousePointer. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareMousePointer", "io.github.thelacspace.lucide.all.SquareMousePointer"), DeprecationLevel.WARNING)
public val LucideIcons.All.Inspect: ImageVector
    @Composable get() = SquareMousePointer
