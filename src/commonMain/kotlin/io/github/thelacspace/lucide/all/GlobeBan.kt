package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GlobeBan") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                arcToRelative(14.48f, 14.48f, 0f, false, true, -4.008f, -10f)
                curveTo(7.993f, 9.136f, 9f, 5.258f, 11f, 2.05f)
                arcTo(10f, 10f, 0f, false, false, 12f, 22f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(15.172f, 3.172f)
                lineToRelative(5.656f, 5.656f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.86f, 14f)
                arcToRelative(14.5f, 14.5f, 0f, false, true, -3.859f, 8f)
                arcToRelative(10f, 10f, 0f, false, false, 9.949f, -9f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                horizontalLineToRelative(10.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 6.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
}

public val LucideIcons.All.GlobeBanDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GlobeBan: ImageVector
    @Composable get() = GlobeBanDefinition.asImageVector()
