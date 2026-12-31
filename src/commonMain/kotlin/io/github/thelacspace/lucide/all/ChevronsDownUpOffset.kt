package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChevronsDownUpOffset") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 17f)
                lineToRelative(5f, -5f)
                lineToRelative(5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(3f, 7f)
                lineToRelative(5f, 5f)
                lineToRelative(5f, -5f)
            }
}

public val LucideIcons.All.ChevronsDownUpOffsetDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChevronsDownUpOffset: ImageVector
    @Composable get() = ChevronsDownUpOffsetDefinition.asImageVector()
