package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BetweenHorizontalEnd") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4.0f, 3.0f)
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
                moveToRelative(22f, 15f)
                lineToRelative(-3f, -3f)
                lineToRelative(3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 14.0f)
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

public val LucideIcons.All.BetweenHorizontalEndDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BetweenHorizontalEnd: ImageVector
    @Composable get() = BetweenHorizontalEndDefinition.asImageVector()


@Deprecated("Renamed to BetweenHorizontalEnd. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BetweenHorizontalEndDefinition", "io.github.thelacspace.lucide.all.BetweenHorizontalEndDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BetweenHorizonalEndDefinition: LucideIconDefinition
    get() = BetweenHorizontalEndDefinition

@Deprecated("Renamed to BetweenHorizontalEnd. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BetweenHorizontalEnd", "io.github.thelacspace.lucide.all.BetweenHorizontalEnd"), DeprecationLevel.WARNING)
public val LucideIcons.All.BetweenHorizonalEnd: ImageVector
    @Composable get() = BetweenHorizontalEnd
