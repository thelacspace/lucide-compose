package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TurkishLira") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(14f, 10f)
                lineToRelative(-8f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 5f)
                lineTo(6f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 12f)
                arcToRelative(8f, 8f, 0f, false, true, -7.003f, 7.937f)
                curveToRelative(-.547f, .07f, -.997f, -.385f, -.997f, -.937f)
                verticalLineTo(4f)
            }
}

public val LucideIcons.All.TurkishLiraDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TurkishLira: ImageVector
    @Composable get() = TurkishLiraDefinition.asImageVector()
