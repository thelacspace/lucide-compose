package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SirenOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 2f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.707f, 7.05f)
                arcToRelative(5f, 5f, 0f, false, true, 4.243f, 4.243f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 17f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.5f, 4.5f)
                lineTo(18f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 12f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 18f)
                verticalLineToRelative(-6f)
                arcToRelative(5f, 5f, 0f, false, true, 1.464f, -3.536f)
            }
}

public val LucideIcons.All.SirenOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SirenOff: ImageVector
    @Composable get() = SirenOffDefinition.asImageVector()
