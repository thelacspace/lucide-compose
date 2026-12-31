package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("EggCrack") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12f, 2f)
                lineToRelative(-.902f, 2.707f)
                arcToRelative(.5f, .5f, 0f, false, false, .121f, .512f)
                lineToRelative(1.928f, 1.927f)
                arcToRelative(.5f, .5f, 0f, false, true, 0f, .707f)
                lineToRelative(-2.293f, 2.293f)
                arcToRelative(.5f, .5f, 0f, false, false, 0f, .707f)
                lineTo(12f, 12f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                curveTo(8f, 2f, 4f, 8f, 4f, 14f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                curveToRelative(0f, -6f, -4f, -12f, -8f, -12f)
            }
}

public val LucideIcons.All.EggCrackDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.EggCrack: ImageVector
    @Composable get() = EggCrackDefinition.asImageVector()
