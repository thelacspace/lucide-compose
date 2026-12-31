package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterZ") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(9f, 8f)
                horizontalLineToRelative(5.501f)
                arcToRelative(.5f, .5f, 0f, false, true, .37f, .836f)
                lineTo(9.13f, 15.164f)
                arcTo(.5f, .5f, 0f, false, false, 9.5f, 16f)
                horizontalLineTo(15f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterZDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterZ: ImageVector
    @Composable get() = CircleLetterZDefinition.asImageVector()
