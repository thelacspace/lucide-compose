package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Earbuds") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(18f, 3f)
                arcToRelative(4f, 4f, 90f, false, false, -4f, 4f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 90f, false, false, 4f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(5f, 5f, 90f, false, false, 3.75f, -1.693f)
                arcToRelative(1f, 1f, 90f, false, false, .25f, -.661f)
                verticalLineTo(5.354f)
                arcToRelative(1f, 1f, 90f, false, false, -.25f, -.661f)
                arcTo(5f, 5f, 90f, false, false, 18f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 3f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(5f, 5f, 0f, false, true, -3.75f, -1.693f)
                arcTo(1f, 1f, 0f, false, true, 2f, 8.646f)
                verticalLineTo(5.354f)
                arcToRelative(1f, 1f, 0f, false, true, .25f, -.661f)
                arcTo(5f, 5f, 0f, false, true, 6f, 3f)
            }
}

public val LucideIcons.All.EarbudsDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Earbuds: ImageVector
    @Composable get() = EarbudsDefinition.asImageVector()
