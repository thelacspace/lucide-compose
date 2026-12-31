package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Tombstone") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 10f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 21f)
                verticalLineTo(10f)
                arcToRelative(7f, 7f, 0f, false, false, -14f, 0f)
                verticalLineToRelative(11f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                horizontalLineToRelative(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 14f)
                horizontalLineToRelative(6f)
            }
}

public val LucideIcons.All.TombstoneDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Tombstone: ImageVector
    @Composable get() = TombstoneDefinition.asImageVector()
