package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonWalkingStick") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(15f, 21f)
                lineToRelative(-1.774f, -4.119f)
                arcToRelative(2f, 2f, 0f, false, false, -.694f, -.85f)
                lineToRelative(-2.275f, -1.584f)
                arcToRelative(2f, 2f, 0f, false, true, -.74f, -2.317f)
                lineTo(11f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 21f)
                verticalLineToRelative(-9f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(4f, 21f)
                lineToRelative(2.429f, -1.62f)
                arcToRelative(2f, 2f, 0f, false, false, .788f, -1.031f)
                lineToRelative(.442f, -1.325f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5f, 12f)
                lineToRelative(1.16f, -2.32f)
                arcToRelative(2f, 2f, 0f, false, true, 1.046f, -.962f)
                lineToRelative(1.436f, -.575f)
                arcTo(2f, 2f, 0f, false, true, 9.385f, 8f)
                horizontalLineToRelative(2.379f)
                arcToRelative(2f, 2f, 0f, false, true, 1.789f, 1.106f)
                lineToRelative(1.036f, 2.071f)
                arcToRelative(2f, 2f, 0f, false, false, 1.303f, 1.046f)
                lineTo(19f, 13f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonWalkingStickDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonWalkingStick: ImageVector
    @Composable get() = PersonWalkingStickDefinition.asImageVector()
