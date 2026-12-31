package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonWheelchair") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5f, 13f)
                arcToRelative(5f, 5f, 0f, false, false, 8f, 6f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 11f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 8f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.256f)
                arcToRelative(1f, 1f, 0f, false, true, .958f, .713f)
                lineToRelative(1.072f, 3.574f)
                arcToRelative(1f, 1f, 0f, false, false, .958f, .713f)
                horizontalLineTo(19f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonWheelchairDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonWheelchair: ImageVector
    @Composable get() = PersonWheelchairDefinition.asImageVector()
