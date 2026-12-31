package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("IndianRupee") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(14f, 20f)
                lineToRelative(-8f, -8f)
                horizontalLineToRelative(4f)
                curveToRelative(5.333f, 0f, 5.333f, -8f, 0f, -8f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 4f)
                horizontalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 8f)
                horizontalLineToRelative(12f)
            }
}

public val LucideIcons.All.IndianRupeeDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.IndianRupee: ImageVector
    @Composable get() = IndianRupeeDefinition.asImageVector()
