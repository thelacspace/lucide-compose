package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterA") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 14f)
                horizontalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 16f)
                lineToRelative(3.453f, -7.648f)
                arcToRelative(.6f, .6f, 0f, false, true, 1.094f, 0f)
                lineTo(16f, 16f)
            }
}

public val LucideIcons.All.CircleLetterADefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterA: ImageVector
    @Composable get() = CircleLetterADefinition.asImageVector()
