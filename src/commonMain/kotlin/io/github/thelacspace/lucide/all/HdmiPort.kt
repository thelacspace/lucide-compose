package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HdmiPort") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(22f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(.5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.6f, .8f)
                lineToRelative(.3f, .4f)
                arcTo(2f, 2f, 0f, false, false, 7f, 16f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 1.6f, -.8f)
                lineToRelative(.3f, -.4f)
                arcToRelative(2f, 2f, 0f, false, true, 1.6f, -.8f)
                horizontalLineToRelative(.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 12f)
                horizontalLineToRelative(8f)
            }
}

public val LucideIcons.All.HdmiPortDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HdmiPort: ImageVector
    @Composable get() = HdmiPortDefinition.asImageVector()
