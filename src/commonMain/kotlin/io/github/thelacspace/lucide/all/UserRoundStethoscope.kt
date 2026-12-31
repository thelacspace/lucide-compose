package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UserRoundStethoscope") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 21f)
                arcToRelative(2f, 2.5f, 0f, false, true, 4f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 13.258f)
                verticalLineTo(18.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 21f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 14.08f)
                verticalLineTo(19f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 8.0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, -10.0f, 0f)
            }
}

public val LucideIcons.All.UserRoundStethoscopeDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UserRoundStethoscope: ImageVector
    @Composable get() = UserRoundStethoscopeDefinition.asImageVector()
