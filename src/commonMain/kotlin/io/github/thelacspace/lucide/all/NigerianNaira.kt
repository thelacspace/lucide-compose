package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("NigerianNaira") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4f, 10f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 14f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 20f)
                verticalLineTo(4.25f)
                arcToRelative(.25f, .25f, 0f, false, true, .455f, -.143f)
                lineToRelative(11.09f, 15.786f)
                arcToRelative(.25f, .25f, 0f, false, false, .455f, -.144f)
                verticalLineTo(4f)
            }
}

public val LucideIcons.All.NigerianNairaDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.NigerianNaira: ImageVector
    @Composable get() = NigerianNairaDefinition.asImageVector()
