package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterG") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12.5f, 12f)
                horizontalLineTo(15f)
                verticalLineToRelative(2.268f)
                arcToRelative(.88f, .88f, 0f, false, true, -.263f, .65f)
                arcTo(4f, 4f, 0f, true, true, 12f, 8f)
                horizontalLineToRelative(2.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterGDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterG: ImageVector
    @Composable get() = CircleLetterGDefinition.asImageVector()
