package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HikingStick") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.5f, 10.5f)
                lineTo(2f, 22f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.352f, 11.648f)
                arcToRelative(1.205f, 1.205f, 0f, false, true, -1.704f, 0f)
                lineToRelative(-2.296f, -2.296f)
                arcToRelative(1.205f, 1.205f, 0f, false, true, 0f, -1.704f)
                lineToRelative(.72f, -.72f)
                arcToRelative(2f, 2f, 0f, false, true, 1.022f, -.546f)
                lineToRelative(.599f, -.12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.569f, -1.57f)
                lineToRelative(.12f, -.598f)
                arcToRelative(2f, 2f, 0f, false, true, .546f, -1.022f)
                lineToRelative(.72f, -.72f)
                arcToRelative(1.205f, 1.205f, 0f, false, true, 1.704f, 0f)
                lineToRelative(2.296f, 2.296f)
                arcToRelative(1.205f, 1.205f, 0f, false, true, 0f, 1.704f)
                lineToRelative(-6.02f, 6.02f)
                arcToRelative(1f, 1f, 0f, true, false, 3f, 3f)
                lineToRelative(.201f, -.201f)
                arcTo(7.4f, 7.4f, 0f, false, false, 21f, 9.93f)
                verticalLineTo(7f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 21f)
                lineToRelative(-3f, -3f)
            }
}

public val LucideIcons.All.HikingStickDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HikingStick: ImageVector
    @Composable get() = HikingStickDefinition.asImageVector()
