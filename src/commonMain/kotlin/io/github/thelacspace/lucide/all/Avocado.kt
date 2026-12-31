package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Avocado") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.465f, 3.464f)
                arcToRelative(5f, 5f, 0f, false, true, 7.07f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 7.072f)
                curveToRelative(-1.204f, 1.203f, -2.38f, 2.89f, -2.614f, 4.577f)
                arcTo(8f, 8f, 0f, true, true, 8.886f, 6.08f)
                curveToRelative(1.687f, -.235f, 3.375f, -1.41f, 4.579f, -2.615f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 14.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.AvocadoDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Avocado: ImageVector
    @Composable get() = AvocadoDefinition.asImageVector()
