package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FolderBox") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(8.25f, 20f)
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
                verticalLineToRelative(.95f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.264f, 13.752f)
                lineTo(17f, 16.5f)
                lineToRelative(4.737f, -2.748f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.995f, 13.014f)
                arcToRelative(2f, 2f, 0f, false, false, -.995f, 1.73f)
                verticalLineToRelative(3.516f)
                arcToRelative(2f, 2f, 0f, false, false, .996f, 1.73f)
                lineToRelative(3f, 1.74f)
                arcToRelative(2f, 2f, 0f, false, false, 2.008f, 0f)
                lineToRelative(3f, -1.74f)
                arcTo(2f, 2f, 0f, false, false, 22f, 18.26f)
                verticalLineToRelative(-3.517f)
                arcToRelative(2f, 2f, 0f, false, false, -.995f, -1.73f)
                lineToRelative(-3f, -1.742f)
                arcToRelative(2f, 2f, 0f, false, false, -1.892f, -.064f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 16.5f)
                verticalLineTo(22f)
            }
}

public val LucideIcons.All.FolderBoxDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FolderBox: ImageVector
    @Composable get() = FolderBoxDefinition.asImageVector()
