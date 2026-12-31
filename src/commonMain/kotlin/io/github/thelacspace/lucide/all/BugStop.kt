package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BugStop") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14.12f, 3.88f)
                lineTo(16f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 11f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                verticalLineToRelative(-9f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 5f)
                arcToRelative(4f, 4f, 0f, false, true, -3.55f, 3.97f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 21f)
                arcToRelative(4f, 4f, 0f, false, true, 3.81f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 5f)
                arcToRelative(4f, 4f, 0f, false, false, 3.55f, 3.97f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                horizontalLineTo(2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 2f)
                lineToRelative(1.88f, 1.88f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 7.13f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(1.13f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.0f, 15.0f)
                horizontalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-4.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.BugStopDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BugStop: ImageVector
    @Composable get() = BugStopDefinition.asImageVector()
