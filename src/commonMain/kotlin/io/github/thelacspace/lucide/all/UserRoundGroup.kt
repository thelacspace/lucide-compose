package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UserRoundGroup") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 21f)
                arcToRelative(5f, 5f, 0f, false, false, -10f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 10.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.507f, -2.868f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.507f, 7.632f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 10.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 13.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5.0f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5.0f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5.0f, 0f)
            }
}

public val LucideIcons.All.UserRoundGroupDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UserRoundGroup: ImageVector
    @Composable get() = UserRoundGroupDefinition.asImageVector()
