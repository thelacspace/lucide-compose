package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ScanBox") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(5.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 17f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 7f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.264f, 9.252f)
                lineTo(12f, 12f)
                lineToRelative(4.737f, -2.748f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.995f, 8.514f)
                arcTo(2f, 2f, 0f, false, false, 7f, 10.244f)
                verticalLineToRelative(3.516f)
                arcToRelative(2f, 2f, 0f, false, false, .996f, 1.73f)
                lineToRelative(3f, 1.74f)
                arcToRelative(2f, 2f, 0f, false, false, 2.008f, 0f)
                lineToRelative(3f, -1.74f)
                arcTo(2f, 2f, 0f, false, false, 17f, 13.76f)
                verticalLineToRelative(-3.517f)
                arcToRelative(2f, 2f, 0f, false, false, -.995f, -1.73f)
                lineToRelative(-3f, -1.742f)
                arcToRelative(2f, 2f, 0f, false, false, -1.892f, -.064f)
                close()
            }
}

public val LucideIcons.All.ScanBoxDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ScanBox: ImageVector
    @Composable get() = ScanBoxDefinition.asImageVector()
