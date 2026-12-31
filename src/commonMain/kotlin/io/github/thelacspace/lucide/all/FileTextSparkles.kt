package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FileTextSparkles") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 9f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.536f, 22f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.5f, 17f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 1.704f, .706f)
                lineToRelative(3.588f, 3.588f)
                arcTo(2.4f, 2.4f, 0f, false, true, 20f, 8f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 13f)
                horizontalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 22f)
                verticalLineToRelative(-4f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 20f)
                horizontalLineToRelative(-4f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 8f)
                verticalLineToRelative(1.127f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 13f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 14f)
                horizontalLineToRelative(-2f)
            }
}

public val LucideIcons.All.FileTextSparklesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FileTextSparkles: ImageVector
    @Composable get() = FileTextSparklesDefinition.asImageVector()
