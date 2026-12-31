package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonSitting") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 18f)
                horizontalLineToRelative(-2.959f)
                arcToRelative(3f, 3f, 0f, false, true, -2.959f, -2.507f)
                lineTo(6f, 9f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 21f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4.153f)
                arcToRelative(1f, 1f, 0f, false, true, -.986f, -.836f)
                lineTo(10f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonSittingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonSitting: ImageVector
    @Composable get() = PersonSittingDefinition.asImageVector()
