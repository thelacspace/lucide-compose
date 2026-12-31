package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChefHat") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 11f)
                verticalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 11f)
                verticalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 12.65f)
                curveToRelative(0f, -.457f, -.316f, -.844f, -.727f, -1.041f)
                arcTo(4f, 4f, 0f, false, true, 7.52f, 4.034f)
                arcToRelative(1.53f, 1.53f, 0f, false, false, 1.367f, -.547f)
                arcToRelative(4f, 4f, 0f, false, true, 6.225f, 0f)
                arcToRelative(1.53f, 1.53f, 0f, false, false, 1.367f, .547f)
                arcToRelative(4f, 4f, 0f, false, true, 2.248f, 7.575f)
                curveToRelative(-.411f, .197f, -.727f, .584f, -.727f, 1.04f)
                verticalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 16f)
                horizontalLineToRelative(12f)
            }
}

public val LucideIcons.All.ChefHatDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChefHat: ImageVector
    @Composable get() = ChefHatDefinition.asImageVector()
