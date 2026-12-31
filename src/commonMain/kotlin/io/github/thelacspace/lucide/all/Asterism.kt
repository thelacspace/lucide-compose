package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Asterism") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14.5f, 15f)
                lineToRelative(7f, 4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14.5f, 19f)
                lineToRelative(7f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 13f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2.5f, 15f)
                lineToRelative(7f, 4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2.5f, 19f)
                lineToRelative(7f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8.5f, 4f)
                lineToRelative(7f, 4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8.5f, 8f)
                lineToRelative(7f, -4f)
            }
}

public val LucideIcons.All.AsterismDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Asterism: ImageVector
    @Composable get() = AsterismDefinition.asImageVector()
