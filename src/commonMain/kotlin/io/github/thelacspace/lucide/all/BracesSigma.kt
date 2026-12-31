package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BracesSigma") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -.999f, -1f)
                horizontalLineTo(9.499f)
                arcToRelative(.5f, .5f, 0f, false, false, -.416f, .777f)
                lineToRelative(1.774f, 2.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.107f)
                lineToRelative(-1.774f, 2.67f)
                arcToRelative(.5f, .5f, 0f, false, false, .416f, .776f)
                horizontalLineToRelative(4.602f)
                arcToRelative(.9f, .9f, 0f, false, false, .9f, -.9f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 21f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 3f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(1f)
            }
}

public val LucideIcons.All.BracesSigmaDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BracesSigma: ImageVector
    @Composable get() = BracesSigmaDefinition.asImageVector()
