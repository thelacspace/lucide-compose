package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CirclePersonArmsSpread") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(15f, 17f)
                lineToRelative(-3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 10f)
                reflectiveCurveToRelative(2f, 1f, 4f, 1f)
                reflectiveCurveToRelative(4f, -1f, 4f, -1f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 17f)
                lineToRelative(3f, -3f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.5f, 7.0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1.0f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1.0f, 0f)
            }
}

public val LucideIcons.All.CirclePersonArmsSpreadDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CirclePersonArmsSpread: ImageVector
    @Composable get() = CirclePersonArmsSpreadDefinition.asImageVector()
