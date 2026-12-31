package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PackagePen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 14.34f)
                verticalLineTo(12f)
                lineToRelative(8.71f, -5f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.511f, 21.141f)
                arcToRelative(2f, 2f, 0f, false, false, .854f, -.506f)
                lineToRelative(4.013f, -4.009f)
                arcToRelative(1f, 1f, 0f, true, false, -3.004f, -3.004f)
                lineToRelative(-4.01f, 4.012f)
                arcToRelative(2f, 2f, 0f, false, false, -.506f, .854f)
                lineToRelative(-.837f, 2.87f)
                arcToRelative(.5f, .5f, 0f, false, false, .599f, .626f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 9.114f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                lineToRelative(-7f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 0f)
                lineToRelative(-7f, 4f)
                arcTo(2f, 2f, 0f, false, false, 3f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 1.73f)
                lineToRelative(5.087f, 2.907f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.29f, 7f)
                lineTo(12f, 12f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(7.5f, 4.27f)
                lineToRelative(9f, 5.15f)
            }
}

public val LucideIcons.All.PackagePenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PackagePen: ImageVector
    @Composable get() = PackagePenDefinition.asImageVector()
