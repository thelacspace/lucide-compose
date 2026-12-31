package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Ghost") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 10f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.528f, 20.472f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.277f, 0f)
                lineToRelative(1.057f, 1.056f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 2.276f, 0f)
                lineToRelative(1.057f, -1.056f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.277f, 0f)
                lineToRelative(1.114f, 1.114f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, 2.414f, -1f)
                verticalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(10.586f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, 2.414f, 1f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 10f)
                verticalLineToRelative(1f)
            }
}

public val LucideIcons.All.GhostDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Ghost: ImageVector
    @Composable get() = GhostDefinition.asImageVector()
