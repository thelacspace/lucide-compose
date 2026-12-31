package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BetweenHorizontalStart") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9.0f, 3.0f)
                horizontalLineToRelative(11.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(5.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-11.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-5.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 9f)
                lineToRelative(3f, 3f)
                lineToRelative(-3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 14.0f)
                horizontalLineToRelative(11.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(5.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-11.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-5.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.BetweenHorizontalStartDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BetweenHorizontalStart: ImageVector
    @Composable get() = BetweenHorizontalStartDefinition.asImageVector()


@Deprecated("Renamed to BetweenHorizontalStart. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BetweenHorizontalStartDefinition", "io.github.thelacspace.lucide.all.BetweenHorizontalStartDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BetweenHorizonalStartDefinition: LucideIconDefinition
    get() = BetweenHorizontalStartDefinition

@Deprecated("Renamed to BetweenHorizontalStart. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BetweenHorizontalStart", "io.github.thelacspace.lucide.all.BetweenHorizontalStart"), DeprecationLevel.WARNING)
public val LucideIcons.All.BetweenHorizonalStart: ImageVector
    @Composable get() = BetweenHorizontalStart
