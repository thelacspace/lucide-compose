package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Shuttlecock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12f, 18f)
                lineToRelative(-6f, -6f)
                lineToRelative(-2.796f, 2.796f)
                arcToRelative(1f, 1f, 0f, false, false, 6f, 6f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(19f, 10f)
                lineToRelative(2.316f, .772f)
                arcToRelative(1f, 1f, 0f, false, true, .684f, .949f)
                verticalLineToRelative(2.535f)
                arcToRelative(1f, 1f, 0f, false, true, -.713f, .958f)
                lineTo(12f, 18f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(3.204f, 14.796f)
                lineToRelative(6f, 6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 12f)
                lineToRelative(2.786f, -9.287f)
                arcTo(1f, 1f, 0f, false, true, 9.744f, 2f)
                horizontalLineToRelative(2.535f)
                arcToRelative(1f, 1f, 0f, false, true, .949f, .684f)
                lineTo(14f, 5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 14f)
                lineToRelative(6f, -9f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                lineToRelative(-9f, 6f)
            }
}

public val LucideIcons.All.ShuttlecockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Shuttlecock: ImageVector
    @Composable get() = ShuttlecockDefinition.asImageVector()
