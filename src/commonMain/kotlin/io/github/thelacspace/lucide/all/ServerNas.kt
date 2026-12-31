package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ServerNas") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 16f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 16f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 16f)
                verticalLineTo(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 16f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 4.0f)
                horizontalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(12.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-12.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.ServerNasDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ServerNas: ImageVector
    @Composable get() = ServerNasDefinition.asImageVector()
