package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BoxDashed") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                verticalLineToRelative(-3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18.268f, 18.732f)
                lineToRelative(1.732f, -1f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, -1.733f)
                verticalLineTo(14f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.7f, 7f)
                lineTo(18f, 8.552f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 10f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                lineToRelative(-1.732f, -1f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 10f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -1.73f)
                lineToRelative(1.732f, -1f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.3f, 7f)
                lineTo(6f, 8.552f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5.732f, 18.732f)
                lineToRelative(-1.732f, -1f)
                arcTo(2f, 2f, 0f, false, true, 3f, 16f)
                verticalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9.268f, 20.732f)
                lineToRelative(1.732f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -.002f)
                lineToRelative(1.732f, -.998f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9.268f, 3.27f)
                lineToRelative(1.732f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 0f)
                lineToRelative(1.732f, 1f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9.468f, 10.54f)
                lineToRelative(2.533f, 1.462f)
                lineToRelative(2.533f, -1.463f)
            }
}

public val LucideIcons.All.BoxDashedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BoxDashed: ImageVector
    @Composable get() = BoxDashedDefinition.asImageVector()
