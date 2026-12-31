package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UsersRoundPlus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.8f, 4.6f)
                arcTo(4f, 4f, 0f, true, true, 16f, 11f)
                arcToRelative(6f, 6f, 0f, false, true, 3.338f, 1.014f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 16f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                arcToRelative(6f, 6f, 0f, false, true, 10.511f, -3.956f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 19f)
                horizontalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 11.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
}

public val LucideIcons.All.UsersRoundPlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UsersRoundPlus: ImageVector
    @Composable get() = UsersRoundPlusDefinition.asImageVector()
