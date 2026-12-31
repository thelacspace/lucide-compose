package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PlayingCard") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.832f, 8.445f)
                arcToRelative(1f, 1f, 0f, false, false, -1.589f, -.098f)
                lineToRelative(-2.075f, 3.098f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.11f)
                lineToRelative(2f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.664f, 0f)
                lineToRelative(2f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.11f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 2.0f)
                horizontalLineToRelative(10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.PlayingCardDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PlayingCard: ImageVector
    @Composable get() = PlayingCardDefinition.asImageVector()
