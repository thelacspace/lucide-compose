package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PlayingCardsFan") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.65f, 7.65f)
                arcToRelative(2f, 2f, 0f, false, true, 2.629f, -1.046f)
                lineToRelative(5.51f, 2.374f)
                arcToRelative(2f, 2f, 0f, false, true, 1.046f, 2.628f)
                lineToRelative(-3.957f, 9.184f)
                arcToRelative(2f, 2f, 0f, false, true, -2.628f, 1.046f)
                lineToRelative(-5.51f, -2.374f)
                arcToRelative(2f, 2f, 0f, false, true, -1.046f, -2.628f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 7.777f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 1.137f, 1.805f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 4.389f)
                lineToRelative(-4.364f, .809f)
                arcToRelative(2f, 2f, 0f, false, false, -1.602f, 2.33f)
                lineToRelative(1.822f, 9.833f)
                arcToRelative(2f, 2f, 0f, false, false, 2.331f, 1.602f)
                lineToRelative(2.542f, -.47f)
            }
}

public val LucideIcons.All.PlayingCardsFanDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PlayingCardsFan: ImageVector
    @Composable get() = PlayingCardsFanDefinition.asImageVector()
