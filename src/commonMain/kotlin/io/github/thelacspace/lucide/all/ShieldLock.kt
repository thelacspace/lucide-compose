package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ShieldLock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20f, 9.807f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                curveToRelative(-2f, 0f, -4.49f, -1.19f, -6.24f, -2.72f)
                arcToRelative(1.17f, 1.17f, 0f, false, false, -1.52f, 0f)
                curveTo(9.5f, 3.8f, 7f, 5f, 5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 3.88f, 2.107f, 6.254f, 5f, 7.796f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 17f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 17.0f)
                horizontalLineToRelative(6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.ShieldLockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ShieldLock: ImageVector
    @Composable get() = ShieldLockDefinition.asImageVector()
