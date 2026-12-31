package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareCode") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10f, 9f)
                lineToRelative(-3f, 3f)
                lineToRelative(3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14f, 15f)
                lineToRelative(3f, -3f)
                lineToRelative(-3f, -3f)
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

public val LucideIcons.All.SquareCodeDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareCode: ImageVector
    @Composable get() = SquareCodeDefinition.asImageVector()


@Deprecated("Renamed to SquareCode. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareCodeDefinition", "io.github.thelacspace.lucide.all.SquareCodeDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CodeSquareDefinition: LucideIconDefinition
    get() = SquareCodeDefinition

@Deprecated("Renamed to SquareCode. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareCode", "io.github.thelacspace.lucide.all.SquareCode"), DeprecationLevel.WARNING)
public val LucideIcons.All.CodeSquare: ImageVector
    @Composable get() = SquareCode
