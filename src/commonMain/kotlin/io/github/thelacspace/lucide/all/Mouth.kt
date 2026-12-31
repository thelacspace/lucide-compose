package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Mouth") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                arcToRelative(50.5f, 50.5f, 0f, false, false, 20f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.457f, 11.159f)
                arcToRelative(1f, 1f, 0f, false, false, -.307f, 1.369f)
                arcToRelative(11.59f, 11.59f, 0f, false, false, 19.7f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -.308f, -1.368f)
                curveToRelative(-2.426f, -1.568f, -3.65f, -2.284f, -5.479f, -3.644f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -3.373f, .208f)
                arcToRelative(1f, 1f, 0f, false, true, -1.38f, 0f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.373f, -.208f)
                curveToRelative(-1.83f, 1.36f, -3.053f, 2.076f, -5.48f, 3.643f)
            }
}

public val LucideIcons.All.MouthDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Mouth: ImageVector
    @Composable get() = MouthDefinition.asImageVector()
