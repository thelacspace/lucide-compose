package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Sword") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 19f)
                lineToRelative(-6f, -6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5f, 21f)
                lineToRelative(-2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 16f)
                lineToRelative(-4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.5f, 17.5f)
                lineTo(20.414f, 6.586f)
                arcTo(2f, 2f, 0f, false, false, 21f, 5.172f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2.172f)
                arcToRelative(2f, 2f, 0f, false, false, -1.414f, .586f)
                lineTo(6.5f, 14.5f)
            }
}

public val LucideIcons.All.SwordDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Sword: ImageVector
    @Composable get() = SwordDefinition.asImageVector()
