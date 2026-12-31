package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UserRoundExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19.99f, 13f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.99f, 21f)
                horizontalLineTo(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 21f)
                arcToRelative(8f, 8f, 0f, false, true, 11.99f, -6.934f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 8.0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, -10.0f, 0f)
            }
}

public val LucideIcons.All.UserRoundExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UserRoundExclamationPoint: ImageVector
    @Composable get() = UserRoundExclamationPointDefinition.asImageVector()
