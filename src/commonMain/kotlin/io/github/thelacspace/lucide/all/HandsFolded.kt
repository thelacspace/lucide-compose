package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HandsFolded") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 14f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.5f, -1f, 3f, -1f, 4f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1f, -.667f, 1.667f, -1f, 2f)
                lineToRelative(-3.5f, 3.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.5f, 1f, 3f, 1f, 4f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1f, .667f, 1.667f, 1f, 2f)
                lineToRelative(3.5f, 3.5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(17.5f, 21.5f)
                lineToRelative(-4.328f, -4.328f)
                arcTo(4f, 4f, 0f, false, true, 12f, 14.343f)
                arcToRelative(4f, 4f, 0f, false, true, -1.172f, 2.829f)
                lineTo(6.5f, 21.5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 17f)
                lineToRelative(5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 17f)
                lineToRelative(-5f, 5f)
            }
}

public val LucideIcons.All.HandsFoldedDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HandsFolded: ImageVector
    @Composable get() = HandsFoldedDefinition.asImageVector()
