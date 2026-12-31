package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Galaxy") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(16.005f, 15.108f)
                arcToRelative(5.041f, 6.52f, 28.25f, false, false, -8.008f, -6.217f)
                arcToRelative(5.041f, 6.52f, 28.25f, false, false, 8.008f, 6.217f)
                arcTo(11.884f, 7.288f, -60.76f, false, true, 4.029f, 7.001f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 21f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 3f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.997f, 8.891f)
                arcToRelative(11.885f, 7.288f, -60.756f, false, true, 11.977f, 8.107f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.0f, 12.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.GalaxyDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Galaxy: ImageVector
    @Composable get() = GalaxyDefinition.asImageVector()
