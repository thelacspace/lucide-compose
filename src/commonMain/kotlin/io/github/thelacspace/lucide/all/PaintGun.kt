package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PaintGun") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 10f)
                verticalLineToRelative(-.172f)
                arcToRelative(2f, 2f, 0f, false, true, .586f, -1.414f)
                lineToRelative(.828f, -.828f)
                arcTo(2f, 2f, 0f, false, false, 13f, 6.172f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3.172f)
                arcToRelative(2f, 2f, 0f, false, false, .586f, 1.414f)
                lineToRelative(.828f, .828f)
                arcTo(2f, 2f, 0f, false, true, 7f, 9.828f)
                verticalLineTo(10f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(12f, 14f)
                lineToRelative(-.81f, 3.242f)
                arcToRelative(1f, 1f, 0f, false, true, -.97f, .758f)
                horizontalLineTo(7f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 12f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.01f, 10f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.01f, 14f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(22.01f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(22.01f, 16f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(22.01f, 8f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(4f, 14f)
                lineToRelative(-1.845f, 7.379f)
                arcTo(.5f, .5f, 0f, false, false, 2.64f, 22f)
                horizontalLineToRelative(2.58f)
                arcToRelative(1f, 1f, 0f, false, false, .97f, -.758f)
                lineTo(8f, 14f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 10.0f)
                horizontalLineToRelative(9.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-9.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-2.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.PaintGunDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PaintGun: ImageVector
    @Composable get() = PaintGunDefinition.asImageVector()
