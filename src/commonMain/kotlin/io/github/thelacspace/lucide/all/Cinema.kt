package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Cinema") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 22f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.03f, 8.44f)
                arcToRelative(.65f, .65f, 0f, false, true, 0f, 1.12f)
                lineToRelative(-4.06f, 2.35f)
                arcToRelative(.64f, .64f, 0f, false, true, -.97f, -.56f)
                verticalLineToRelative(-4.7f)
                arcToRelative(.647f, .647f, 0f, false, true, .96f, -.56f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 22f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 2.0f)
                horizontalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.CinemaDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Cinema: ImageVector
    @Composable get() = CinemaDefinition.asImageVector()
