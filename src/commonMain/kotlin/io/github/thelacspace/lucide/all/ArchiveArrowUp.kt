package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ArchiveArrowUp") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 13f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 8f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 8f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 16f)
                lineToRelative(3f, -3f)
                lineToRelative(3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 3.0f)
                horizontalLineToRelative(18.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-18.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.ArchiveArrowUpDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ArchiveArrowUp: ImageVector
    @Composable get() = ArchiveArrowUpDefinition.asImageVector()


@Deprecated("Renamed to ArchiveArrowUp. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArchiveArrowUpDefinition", "io.github.thelacspace.lucide.all.ArchiveArrowUpDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArchiveRestoreDefinition: LucideIconDefinition
    get() = ArchiveArrowUpDefinition

@Deprecated("Renamed to ArchiveArrowUp. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArchiveArrowUp", "io.github.thelacspace.lucide.all.ArchiveArrowUp"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArchiveRestore: ImageVector
    @Composable get() = ArchiveArrowUp
