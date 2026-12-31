package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MountainSnow") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(4.557f, 12.585f)
                lineToRelative(3.161f, 3.1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.475f, -.082f)
                lineToRelative(1.835f, -2.248f)
                arcToRelative(1f, 1f, 0f, false, true, 1.49f, -.068f)
                lineToRelative(1.407f, 1.438f)
                arcToRelative(1f, 1f, 0f, false, false, 1.347f, .076f)
                lineToRelative(3.821f, -3.114f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.895f, 2.553f)
                arcToRelative(1f, 1f, 0f, false, false, -1.777f, -.021f)
                lineToRelative(-.06f, .135f)
                lineToRelative(-6f, 17f)
                arcTo(1f, 1f, 0f, false, false, 3.001f, 21f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, false, .941f, -1.336f)
                lineToRelative(-5f, -14f)
                arcToRelative(1f, 1f, 0f, false, false, -1.717f, -.296f)
                lineToRelative(-1.208f, 1.993f)
                arcToRelative(1f, 1f, 0f, false, true, -1.752f, -.067f)
                close()
            }
}

public val LucideIcons.All.MountainSnowDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MountainSnow: ImageVector
    @Composable get() = MountainSnowDefinition.asImageVector()
