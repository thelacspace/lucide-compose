package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Regex") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 3f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(12.67f, 5.5f)
                lineToRelative(8.66f, 5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(12.67f, 10.5f)
                lineToRelative(8.66f, -5f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 15.0f)
                horizontalLineToRelative(2.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(2.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-2.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-2.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.RegexDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Regex: ImageVector
    @Composable get() = RegexDefinition.asImageVector()
