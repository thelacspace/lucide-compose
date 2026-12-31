package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UserRoundShield") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 21f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                arcToRelative(5f, 5f, 0f, true, true, 4.845f, -3.759f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 17.5f)
                curveToRelative(0f, 2.5f, -1.75f, 3.75f, -3.83f, 4.474f)
                arcToRelative(.5f, .5f, 0f, false, true, -.335f, -.005f)
                curveTo(15.75f, 21.25f, 14f, 20f, 14f, 17.5f)
                verticalLineTo(14f)
                arcToRelative(.5f, .5f, 0f, false, true, .5f, -.499f)
                curveToRelative(1f, 0f, 2.25f, -.6f, 3.12f, -1.36f)
                arcToRelative(.6f, .6f, 0f, false, true, .76f, -.001f)
                curveToRelative(.875f, .765f, 2.12f, 1.36f, 3.12f, 1.36f)
                arcToRelative(.5f, .5f, 0f, false, true, .5f, .5f)
                close()
            }
}

public val LucideIcons.All.UserRoundShieldDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UserRoundShield: ImageVector
    @Composable get() = UserRoundShieldDefinition.asImageVector()
