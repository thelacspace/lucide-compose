package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CloudDownload") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 21f)
                verticalLineToRelative(-8f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 16.748f)
                arcTo(7f, 7f, 0f, true, true, 15.71f, 9f)
                horizontalLineToRelative(1.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 1.5f, 8.742f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 18f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
            }
}

public val LucideIcons.All.CloudDownloadDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CloudDownload: ImageVector
    @Composable get() = CloudDownloadDefinition.asImageVector()


@Deprecated("Renamed to CloudDownload. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CloudDownloadDefinition", "io.github.thelacspace.lucide.all.CloudDownloadDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.DownloadCloudDefinition: LucideIconDefinition
    get() = CloudDownloadDefinition

@Deprecated("Renamed to CloudDownload. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CloudDownload", "io.github.thelacspace.lucide.all.CloudDownload"), DeprecationLevel.WARNING)
public val LucideIcons.All.DownloadCloud: ImageVector
    @Composable get() = CloudDownload
