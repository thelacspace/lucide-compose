package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Cupcake") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                verticalLineToRelative(-9f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 4f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                lineToRelative(-.004f, .125f)
                arcTo(4f, 4f, 0f, false, true, 21f, 11f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(15.5f, 22f)
                lineToRelative(1.5f, -9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, .919f, 1.394f)
                lineToRelative(-2.74f, 6.394f)
                arcTo(2f, 2f, 0f, false, true, 17.34f, 22f)
                horizontalLineTo(6.659f)
                arcToRelative(2f, 2f, 0f, false, true, -1.838f, -1.212f)
                lineToRelative(-2.74f, -6.394f)
                arcTo(1f, 1f, 0f, false, true, 3f, 13f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 13f)
                verticalLineToRelative(-2f)
                arcToRelative(4f, 4f, 0f, false, true, 3.003f, -3.875f)
                lineTo(6f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.5f, 22f)
                lineTo(7f, 13f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 4.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.CupcakeDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Cupcake: ImageVector
    @Composable get() = CupcakeDefinition.asImageVector()
