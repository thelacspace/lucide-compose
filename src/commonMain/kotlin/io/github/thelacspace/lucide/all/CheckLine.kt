package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CheckLine") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20f, 4f)
                lineTo(9f, 15f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 19f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 15f)
                lineToRelative(-5f, -5f)
            }
}

public val LucideIcons.All.CheckLineDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CheckLine: ImageVector
    @Composable get() = CheckLineDefinition.asImageVector()
