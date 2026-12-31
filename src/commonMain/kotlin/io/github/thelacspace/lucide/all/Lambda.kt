package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Lambda") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11.38f, 10f)
                lineTo(5f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                curveToRelative(-4.87f, -.003f, -5.052f, -16f, -10f, -16f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
            }
}

public val LucideIcons.All.LambdaDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Lambda: ImageVector
    @Composable get() = LambdaDefinition.asImageVector()
