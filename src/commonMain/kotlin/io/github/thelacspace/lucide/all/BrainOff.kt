package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BrainOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 18f)
                verticalLineToRelative(-6f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 5f)
                verticalLineToRelative(1.344f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.707f, 6.293f)
                arcTo(3f, 3f, 0f, true, false, 12f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -4.124f, -2.781f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.997f, 5.125f)
                arcToRelative(4f, 4f, 0f, false, true, 2.526f, 5.77f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.644f, 19.644f)
                arcTo(4f, 4f, 0f, false, true, 12f, 18f)
                arcToRelative(4f, 4f, 0f, true, true, -7.967f, -.517f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 10.536f)
                arcToRelative(4f, 4f, 0f, false, true, 1.533f, 5.34f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.477f, 10.895f)
                arcToRelative(4f, 4f, 0f, false, true, 1.876f, -5.542f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 18f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -7.464f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 13f)
                arcToRelative(4.17f, 4.17f, 0f, false, false, 2.166f, -1.5f)
                arcToRelative(4f, 4f, 0f, false, false, .138f, -.196f)
            }
}

public val LucideIcons.All.BrainOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BrainOff: ImageVector
    @Composable get() = BrainOffDefinition.asImageVector()
