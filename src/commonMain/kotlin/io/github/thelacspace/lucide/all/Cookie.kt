package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Cookie") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 17f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.496f, 2f)
                curveToRelative(.324f, -.016f, .558f, .292f, .529f, .615f)
                arcToRelative(4f, 4f, 0f, false, false, 4.235f, 4.368f)
                arcToRelative(.713f, .713f, 0f, false, true, .758f, .757f)
                arcToRelative(4f, 4f, 0f, false, false, 4.366f, 4.237f)
                curveToRelative(.323f, -.03f, .63f, .204f, .614f, .527f)
                arcToRelative(10f, 10f, 0f, false, true, -2.915f, 6.566f)
                arcTo(1f, 1f, 0f, true, true, 4.93f, 4.918f)
                arcTo(10f, 10f, 0f, false, true, 11.496f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 16f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 3f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 4f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 8f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 14f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 8f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.CookieDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Cookie: ImageVector
    @Composable get() = CookieDefinition.asImageVector()
