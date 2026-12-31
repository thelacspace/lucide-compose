package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Zap") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15.914f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.474f, -1.561f)
                lineToRelative(-9f, 9f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 14f)
                horizontalLineToRelative(4.002f)
                arcToRelative(.5f, .5f, 0f, false, true, .471f, .666f)
                lineTo(8.086f, 20f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.475f, 1.56f)
                lineToRelative(9f, -9f)
                arcTo(1.5f, 1.5f, 0f, false, false, 18.5f, 10f)
                horizontalLineToRelative(-3.997f)
                arcToRelative(.5f, .5f, 0f, false, true, -.472f, -.667f)
                close()
            }
}

public val LucideIcons.All.ZapDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Zap: ImageVector
    @Composable get() = ZapDefinition.asImageVector()
