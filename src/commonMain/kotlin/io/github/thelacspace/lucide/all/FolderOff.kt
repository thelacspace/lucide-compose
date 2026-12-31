package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FolderOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 7.656f)
                verticalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(10.344f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.177f, 3.177f)
                arcTo(2f, 2f, 0f, false, true, 4f, 3f)
                horizontalLineToRelative(3.93f)
                arcToRelative(2f, 2f, 0f, false, true, 1.67f, .9f)
                lineToRelative(.81f, 1.2f)
                arcToRelative(2f, 2f, 0f, false, false, 1.69f, .9f)
                horizontalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
            }
}

public val LucideIcons.All.FolderOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FolderOff: ImageVector
    @Composable get() = FolderOffDefinition.asImageVector()
