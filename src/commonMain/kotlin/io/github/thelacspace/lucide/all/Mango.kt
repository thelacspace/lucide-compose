package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Mango") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(17f, 6f)
                lineToRelative(3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 22f)
                arcToRelative(4f, 4f, 0f, false, true, -2.62f, -7.023f)
                arcTo(2f, 2f, 0f, false, false, 5f, 13.383f)
                verticalLineTo(10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcTo(12f, 12f, 0f, false, true, 9f, 22f)
                close()
            }
}

public val LucideIcons.All.MangoDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Mango: ImageVector
    @Composable get() = MangoDefinition.asImageVector()
