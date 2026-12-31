package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BugPlay") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14.12f, 3.88f)
                lineTo(16f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 11.204f)
                verticalLineTo(11f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                verticalLineToRelative(-9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 5f)
                arcToRelative(4f, 4f, 0f, false, true, -3.55f, 3.97f)
            }
            lucidePath(strokeWidth) {
                moveTo(21.033f, 17.44f)
                arcToRelative(.65f, .65f, 0f, false, true, 0f, 1.12f)
                lineToRelative(-4.065f, 2.352f)
                arcToRelative(.65f, .65f, 0f, false, true, -.968f, -.56f)
                verticalLineToRelative(-4.704f)
                arcToRelative(.65f, .65f, 0f, false, true, .967f, -.56f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 21f)
                arcToRelative(4f, 4f, 0f, false, true, 3.81f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 5f)
                arcToRelative(4f, 4f, 0f, false, false, 3.55f, 3.97f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 2f)
                lineToRelative(1.88f, 1.88f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 7.13f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(1.13f)
            }
}

public val LucideIcons.All.BugPlayDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BugPlay: ImageVector
    @Composable get() = BugPlayDefinition.asImageVector()
