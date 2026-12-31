package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CloudUpload") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 13f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 16.75f)
                arcTo(7f, 7f, 0f, true, true, 15.71f, 9f)
                horizontalLineToRelative(1.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 1.5f, 8.742f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 16f)
                lineToRelative(3f, -3f)
                lineToRelative(3f, 3f)
            }
}

public val LucideIcons.All.CloudUploadDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CloudUpload: ImageVector
    @Composable get() = CloudUploadDefinition.asImageVector()


@Deprecated("Renamed to CloudUpload. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CloudUploadDefinition", "io.github.thelacspace.lucide.all.CloudUploadDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.UploadCloudDefinition: LucideIconDefinition
    get() = CloudUploadDefinition

@Deprecated("Renamed to CloudUpload. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CloudUpload", "io.github.thelacspace.lucide.all.CloudUpload"), DeprecationLevel.WARNING)
public val LucideIcons.All.UploadCloud: ImageVector
    @Composable get() = CloudUpload
