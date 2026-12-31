package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TennisBall") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                arcTo(10f, 10f, 0f, false, false, 12f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, 10f)
            }
}

public val LucideIcons.All.TennisBallDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TennisBall: ImageVector
    @Composable get() = TennisBallDefinition.asImageVector()
