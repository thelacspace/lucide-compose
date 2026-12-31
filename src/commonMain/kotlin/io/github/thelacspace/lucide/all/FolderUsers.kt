package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FolderUsers") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.254f, 20f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(3.9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.69f, .9f)
                lineToRelative(.81f, 1.2f)
                arcToRelative(2f, 2f, 0f, false, false, 1.67f, .9f)
                horizontalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.255f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 15.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 22f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 22f)
                arcToRelative(4f, 4f, 0f, false, false, -1.76f, -3.314f)
                arcToRelative(1f, 1f, 0f, false, true, -.14f, -1.543f)
                arcToRelative(3f, 3f, 0f, false, false, -.6f, -4.741f)
            }
}

public val LucideIcons.All.FolderUsersDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FolderUsers: ImageVector
    @Composable get() = FolderUsersDefinition.asImageVector()
