package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("VectorSquare") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17.055f, 4.533f)
                arcToRelative(24f, 24f, 0f, false, false, -10.11f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.467f, 17.055f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -10.11f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.533f, 6.945f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, 10.11f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.945f, 19.467f)
                arcToRelative(24f, 24f, 0f, false, false, 10.11f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.0f, 19.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.0f, 5.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 19.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 5.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.VectorSquareDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.VectorSquare: ImageVector
    @Composable get() = VectorSquareDefinition.asImageVector()
