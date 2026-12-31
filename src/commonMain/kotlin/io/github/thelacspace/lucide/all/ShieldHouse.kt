package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ShieldHouse") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 22f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, .445f, -.832f)
                lineToRelative(3f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.11f, 0f)
                lineToRelative(3f, 2f)
                arcTo(1f, 1f, 0f, false, true, 22f, 17f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 22f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 10.418f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                curveToRelative(-2f, 0f, -4.49f, -1.19f, -6.24f, -2.72f)
                arcToRelative(1.17f, 1.17f, 0f, false, false, -1.52f, 0f)
                curveTo(9.5f, 3.8f, 7f, 5f, 5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 4.602f, 2.67f, 7.1f, 6.037f, 8.603f)
            }
}

public val LucideIcons.All.ShieldHouseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ShieldHouse: ImageVector
    @Composable get() = ShieldHouseDefinition.asImageVector()
