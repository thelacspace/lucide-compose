package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Grid2x2Check") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 3f)
                verticalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 19f)
                lineToRelative(2f, 2f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.Grid2x2CheckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Grid2x2Check: ImageVector
    @Composable get() = Grid2x2CheckDefinition.asImageVector()


@Deprecated("Renamed to Grid2x2Check. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid2x2CheckDefinition", "io.github.thelacspace.lucide.all.Grid2x2CheckDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid2X2CheckDefinition: LucideIconDefinition
    get() = Grid2x2CheckDefinition

@Deprecated("Renamed to Grid2x2Check. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid2x2Check", "io.github.thelacspace.lucide.all.Grid2x2Check"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid2X2Check: ImageVector
    @Composable get() = Grid2x2Check
