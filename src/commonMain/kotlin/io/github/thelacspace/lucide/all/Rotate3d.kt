package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Rotate3d") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(15.194f, 13.707f)
                lineToRelative(3.814f, 1.86f)
                lineToRelative(-1.86f, 3.814f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.472f, 7.528f)
                arcTo(5f, 10f, 0f, true, false, 13f, 21.798f)
            }
            lucidePath(strokeWidth) {
                moveTo(21.798f, 11f)
                arcTo(10f, 5f, 0f, true, false, 19f, 15.57f)
            }
}

public val LucideIcons.All.Rotate3dDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Rotate3d: ImageVector
    @Composable get() = Rotate3dDefinition.asImageVector()


@Deprecated("Renamed to Rotate3d. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Rotate3dDefinition", "io.github.thelacspace.lucide.all.Rotate3dDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Rotate3DDefinition: LucideIconDefinition
    get() = Rotate3dDefinition

@Deprecated("Renamed to Rotate3d. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Rotate3d", "io.github.thelacspace.lucide.all.Rotate3d"), DeprecationLevel.WARNING)
public val LucideIcons.All.Rotate3D: ImageVector
    @Composable get() = Rotate3d
