package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FileBox") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.692f, 22f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -.706f, -1.706f)
                lineToRelative(-3.588f, -3.588f)
                arcTo(2.4f, 2.4f, 0f, false, false, 14f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.804f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.264f, 13.752f)
                lineTo(7f, 16.5f)
                lineToRelative(4.737f, -2.748f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.995f, 13.014f)
                arcTo(2f, 2f, 0f, false, false, 2f, 14.744f)
                verticalLineToRelative(3.516f)
                arcToRelative(2f, 2f, 0f, false, false, .996f, 1.73f)
                lineToRelative(3f, 1.74f)
                arcToRelative(2f, 2f, 0f, false, false, 2.008f, 0f)
                lineToRelative(3f, -1.74f)
                arcTo(2f, 2f, 0f, false, false, 12f, 18.26f)
                verticalLineToRelative(-3.517f)
                arcToRelative(2f, 2f, 0f, false, false, -.995f, -1.73f)
                lineToRelative(-3f, -1.742f)
                arcToRelative(2f, 2f, 0f, false, false, -1.892f, -.064f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 16.5f)
                verticalLineTo(22f)
            }
}

public val LucideIcons.All.FileBoxDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FileBox: ImageVector
    @Composable get() = FileBoxDefinition.asImageVector()
