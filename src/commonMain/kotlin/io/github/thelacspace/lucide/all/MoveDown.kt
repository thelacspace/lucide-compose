package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MoveDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(8f, 18f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(20f)
            }
}

public val LucideIcons.All.MoveDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MoveDown: ImageVector
    @Composable get() = MoveDownDefinition.asImageVector()
