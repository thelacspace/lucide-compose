package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SprayCan") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12f, 19f)
                lineToRelative(8f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 6f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 8.172f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3.172f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 11f)
                lineToRelative(-8f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 10f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 2f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 6f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 4f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 8f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.SprayCanDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SprayCan: ImageVector
    @Composable get() = SprayCanDefinition.asImageVector()
