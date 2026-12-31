package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LockKeyholeOpen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.0f, 16.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 10.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(8.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-8.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 10f)
                verticalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, 9.33f, -2.5f)
            }
}

public val LucideIcons.All.LockKeyholeOpenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LockKeyholeOpen: ImageVector
    @Composable get() = LockKeyholeOpenDefinition.asImageVector()


@Deprecated("Renamed to LockKeyholeOpen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LockKeyholeOpenDefinition", "io.github.thelacspace.lucide.all.LockKeyholeOpenDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnlockKeyholeDefinition: LucideIconDefinition
    get() = LockKeyholeOpenDefinition

@Deprecated("Renamed to LockKeyholeOpen. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LockKeyholeOpen", "io.github.thelacspace.lucide.all.LockKeyholeOpen"), DeprecationLevel.WARNING)
public val LucideIcons.All.UnlockKeyhole: ImageVector
    @Composable get() = LockKeyholeOpen
