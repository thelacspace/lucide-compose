package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UsersCollaboration") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.925f, 3.047f)
                arcToRelative(9f, 9f, 0f, false, true, 7.616f, 6.11f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 22f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.889f, 15.9f)
                arcToRelative(9f, 9f, 0f, false, false, 5.247f, 4.632f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 14.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 4.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.UsersCollaborationDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UsersCollaboration: ImageVector
    @Composable get() = UsersCollaborationDefinition.asImageVector()
