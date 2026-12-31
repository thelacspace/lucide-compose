package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleUser") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 10.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 20.662f)
                verticalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.662f)
            }
}

public val LucideIcons.All.CircleUserDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleUser: ImageVector
    @Composable get() = CircleUserDefinition.asImageVector()


@Deprecated("Renamed to CircleUser. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleUserDefinition", "io.github.thelacspace.lucide.all.CircleUserDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UserCircleDefinition: LucideIconDefinition
    get() = CircleUserDefinition

@Deprecated("Renamed to CircleUser. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleUser", "io.github.thelacspace.lucide.all.CircleUser"), DeprecationLevel.WARNING)
public val LucideIcons.All.UserCircle: ImageVector
    @Composable get() = CircleUser
