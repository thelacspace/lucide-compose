package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UsersRoundCollaboration") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20.453f, 8.911f)
                arcToRelative(9f, 9f, 0f, false, false, -6.696f, -5.738f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 22f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                arcToRelative(4f, 4f, 0f, false, true, 7.963f, -.543f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.889f, 15.9f)
                arcToRelative(9f, 9f, 0f, false, false, 5.247f, 4.632f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 15.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 5.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.UsersRoundCollaborationDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UsersRoundCollaboration: ImageVector
    @Composable get() = UsersRoundCollaborationDefinition.asImageVector()
