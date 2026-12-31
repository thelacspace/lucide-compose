package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("EthernetPort") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 8f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 8f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 8f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 17f)
                arcToRelative(2f, 2f, 0f, false, false, -1.765f, 1.059f)
                lineToRelative(-.47f, .882f)
                arcTo(2f, 2f, 0f, false, true, 15f, 20f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -1.765f, -1.059f)
                lineToRelative(-.47f, -.882f)
                arcTo(2f, 2f, 0f, false, false, 5f, 17f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 8f)
                verticalLineToRelative(1f)
            }
}

public val LucideIcons.All.EthernetPortDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.EthernetPort: ImageVector
    @Composable get() = EthernetPortDefinition.asImageVector()
