package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FolderNetwork") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 14f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.2f, .6f)
                lineToRelative(.6f, .8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.2f, .6f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 20f)
                horizontalLineToRelative(-7f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 20f)
                horizontalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 20.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.FolderNetworkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FolderNetwork: ImageVector
    @Composable get() = FolderNetworkDefinition.asImageVector()
