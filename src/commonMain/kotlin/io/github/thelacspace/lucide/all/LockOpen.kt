package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LockOpen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.0f, 11.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(7.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-7.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 11f)
                verticalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, 9.9f, -1f)
            }
}

public val LucideIcons.All.LockOpenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LockOpen: ImageVector
    @Composable get() = LockOpenDefinition.asImageVector()


@Deprecated("Renamed to LockOpen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LockOpenDefinition", "io.github.thelacspace.lucide.all.LockOpenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnlockDefinition: LucideIconDefinition
    get() = LockOpenDefinition

@Deprecated("Renamed to LockOpen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LockOpen", "io.github.thelacspace.lucide.all.LockOpen"), DeprecationLevel.WARNING)
public val LucideIcons.All.Unlock: ImageVector
    @Composable get() = LockOpen
