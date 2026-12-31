package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Mountain") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9.895f, 2.553f)
                arcToRelative(1f, 1f, 0f, false, false, -1.777f, -.021f)
                lineToRelative(-.061f, .135f)
                lineToRelative(-6f, 17f)
                arcTo(1f, 1f, 0f, false, false, 3f, 21f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, false, .942f, -1.336f)
                lineToRelative(-5f, -14f)
                arcToRelative(1f, 1f, 0f, false, false, -1.717f, -.296f)
                lineToRelative(-1.208f, 1.993f)
                arcToRelative(1f, 1f, 0f, false, true, -1.752f, -.067f)
                close()
            }
}

public val LucideIcons.All.MountainDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Mountain: ImageVector
    @Composable get() = MountainDefinition.asImageVector()
