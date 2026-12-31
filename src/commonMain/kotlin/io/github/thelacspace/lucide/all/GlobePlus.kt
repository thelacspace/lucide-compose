package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GlobePlus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15.929f, 10.563f)
                arcTo(14.5f, 14.5f, 0f, false, true, 12f, 22f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -20f)
                arcToRelative(15f, 15f, 0f, false, true, .68f, .768f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 2f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(21.92f, 10.734f)
                arcTo(10f, 10f, 0f, false, true, 12f, 22f)
                arcToRelative(14.5f, 14.5f, 0f, false, true, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, true, 1.266f, .08f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 5f)
                horizontalLineToRelative(-6f)
            }
}

public val LucideIcons.All.GlobePlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GlobePlus: ImageVector
    @Composable get() = GlobePlusDefinition.asImageVector()
