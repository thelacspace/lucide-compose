package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("GuitarElectric") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12.172f, 11.828f)
                lineToRelative(4.242f, -4.242f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.414f, 7.586f)
                arcTo(2f, 2f, 0f, false, false, 17f, 6.172f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.177f, -1.823f)
                lineTo(20.59f, 2.09f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 1.32f)
                lineToRelative(-1.088f, 2.412f)
                arcTo(2f, 2f, 0f, false, true, 19f, 7f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -1.586f, .586f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 16f)
                lineToRelative(2f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.23f, 9.85f)
                arcToRelative(3f, 3f, 0f, false, true, 1.28f, -1.454f)
                arcToRelative(1f, 1f, 0f, false, true, 1.496f, .815f)
                arcToRelative(4f, 4f, 0f, false, false, 3.783f, 3.783f)
                arcToRelative(1f, 1f, 0f, false, true, .815f, 1.496f)
                arcToRelative(3f, 3f, 0f, false, true, -1.454f, 1.28f)
                lineToRelative(-.92f, .38f)
                arcTo(2f, 2f, 0f, false, false, 12f, 18f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 1.85f, -1.23f)
                close()
            }
}

public val LucideIcons.All.GuitarElectricDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.GuitarElectric: ImageVector
    @Composable get() = GuitarElectricDefinition.asImageVector()
