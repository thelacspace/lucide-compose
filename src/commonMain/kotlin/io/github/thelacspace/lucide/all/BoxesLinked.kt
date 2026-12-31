package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BoxesLinked") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 6f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.21f, 15.202f)
                lineTo(18f, 17.4f)
                verticalLineTo(22f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.796f, 14.611f)
                arcTo(1.6f, 1.6f, 0f, false, false, 14f, 15.995f)
                verticalLineToRelative(3.013f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, .797f, 1.384f)
                lineToRelative(2.4f, 1.392f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 1.606f, 0f)
                lineToRelative(2.4f, -1.392f)
                arcTo(1.6f, 1.6f, 0f, false, false, 22f, 19.008f)
                verticalLineToRelative(-3.013f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -.796f, -1.384f)
                lineToRelative(-2.4f, -1.394f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -1.514f, -.051f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 17.4f)
                lineToRelative(3.79f, -2.198f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.21f, 4.202f)
                lineTo(6f, 6.4f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.796f, 3.611f)
                arcTo(1.6f, 1.6f, 0f, false, false, 2f, 4.995f)
                verticalLineToRelative(3.013f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, .797f, 1.384f)
                lineToRelative(2.4f, 1.392f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, 1.606f, 0f)
                lineToRelative(2.4f, -1.392f)
                arcTo(1.6f, 1.6f, 0f, false, false, 10f, 8.008f)
                verticalLineTo(4.995f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -.796f, -1.384f)
                lineToRelative(-2.4f, -1.394f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -1.514f, -.052f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(6f, 6.4f)
                lineToRelative(3.79f, -2.198f)
            }
}

public val LucideIcons.All.BoxesLinkedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BoxesLinked: ImageVector
    @Composable get() = BoxesLinkedDefinition.asImageVector()
