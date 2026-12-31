package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SwissFranc") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 10f)
                horizontalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(10f, 20f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 16f)
                horizontalLineToRelative(9f)
            }
}

public val LucideIcons.All.SwissFrancDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SwissFranc: ImageVector
    @Composable get() = SwissFrancDefinition.asImageVector()
