package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GeorgianLari") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 10f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 10f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 13f)
                arcToRelative(7f, 7f, 0f, true, false, -7f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 20f)
                horizontalLineToRelative(14f)
            }
}

public val LucideIcons.All.GeorgianLariDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GeorgianLari: ImageVector
    @Composable get() = GeorgianLariDefinition.asImageVector()
