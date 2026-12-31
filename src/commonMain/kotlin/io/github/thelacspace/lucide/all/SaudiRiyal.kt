package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SaudiRiyal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 2.977f)
                verticalLineToRelative(13.19f)
                arcToRelative(2f, 2f, 0f, false, true, -1.23f, 1.846f)
                lineTo(4f, 19.999f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 4f)
                verticalLineToRelative(9.523f)
                arcToRelative(1f, 1f, 0f, false, false, 1.371f, .928f)
                lineTo(19f, 13f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(19f, 18f)
                lineToRelative(-5f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 8f)
                lineTo(4f, 14f)
            }
}

public val LucideIcons.All.SaudiRiyalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SaudiRiyal: ImageVector
    @Composable get() = SaudiRiyalDefinition.asImageVector()
