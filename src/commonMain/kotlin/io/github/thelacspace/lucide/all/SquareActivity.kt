package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SquareActivity") { strokeWidth ->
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
                moveTo(17f, 12f)
                horizontalLineToRelative(-2f)
                lineToRelative(-2f, 5f)
                lineToRelative(-2f, -10f)
                lineToRelative(-2f, 5f)
                horizontalLineTo(7f)
            }
}

public val LucideIcons.All.SquareActivityDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SquareActivity: ImageVector
    @Composable get() = SquareActivityDefinition.asImageVector()


@Deprecated("Renamed to SquareActivity. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareActivityDefinition", "io.github.thelacspace.lucide.all.SquareActivityDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ActivitySquareDefinition: LucideIconDefinition
    get() = SquareActivityDefinition

@Deprecated("Renamed to SquareActivity. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SquareActivity", "io.github.thelacspace.lucide.all.SquareActivity"), DeprecationLevel.WARNING)
public val LucideIcons.All.ActivitySquare: ImageVector
    @Composable get() = SquareActivity
