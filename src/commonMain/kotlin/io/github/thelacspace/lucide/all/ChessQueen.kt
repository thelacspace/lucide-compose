package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChessQueen") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10.68f, 5.499f)
                lineToRelative(-.996f, 4.982f)
                arcToRelative(.65f, .65f, 0f, false, true, -1.131f, .295f)
                lineTo(5.885f, 7.663f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.32f, 5.5f)
                lineToRelative(.995f, 4.98f)
                arcToRelative(.65f, .65f, 0f, false, false, 1.131f, .296f)
                lineToRelative(2.668f, -3.113f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.428f, 8.952f)
                lineTo(17.5f, 18f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 20f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(6.5f, 18f)
                lineTo(3.571f, 8.952f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 4.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.0f, 7.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 7.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.ChessQueenDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChessQueen: ImageVector
    @Composable get() = ChessQueenDefinition.asImageVector()
