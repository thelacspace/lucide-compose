package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PerfumeBottle") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5f, 22f)
                horizontalLineToRelative(6.072f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 5f)
                curveToRelative(8f, -1f, 8.328f, 7.676f, 5f, 9.536f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.802f, 10.308f)
                curveTo(14.776f, 9.465f, 14f, 8.496f, 14f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 2f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 7f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 4.5f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.127f, 22f)
                arcTo(8f, 8f, 0f, false, true, 4f, 15f)
                arcToRelative(3f, 3f, 0f, false, true, .879f, -2.121f)
                curveTo(6.879f, 10.879f, 10f, 10f, 10f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 18.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 2.0f)
                horizontalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.PerfumeBottleDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PerfumeBottle: ImageVector
    @Composable get() = PerfumeBottleDefinition.asImageVector()
