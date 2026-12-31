package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FileLock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4f, 9.8f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 1.706f, .706f)
                lineToRelative(3.588f, 3.588f)
                arcTo(2.4f, 2.4f, 0f, false, true, 20f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 17f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 17.0f)
                horizontalLineToRelative(6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.FileLockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FileLock: ImageVector
    @Composable get() = FileLockDefinition.asImageVector()


@Deprecated("Renamed to FileLock. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FileLockDefinition", "io.github.thelacspace.lucide.all.FileLockDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.FileLock2Definition: LucideIconDefinition
    get() = FileLockDefinition

@Deprecated("Renamed to FileLock. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FileLock", "io.github.thelacspace.lucide.all.FileLock"), DeprecationLevel.WARNING)
public val LucideIcons.All.FileLock2: ImageVector
    @Composable get() = FileLock
