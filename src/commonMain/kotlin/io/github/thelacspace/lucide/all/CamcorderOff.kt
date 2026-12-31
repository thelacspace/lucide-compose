package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CamcorderOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 10f)
                arcToRelative(2f, 2f, 0f, true, true, -2f, -2f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.002f, 4.344f)
                arcTo(6f, 6f, 0f, false, true, 13.659f, 8f)
                horizontalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -.767f, 1.575f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 14.472f)
                verticalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5.914f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3.606f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.123f, 13.123f)
                arcToRelative(6f, 6f, 0f, true, true, -8.246f, -8.246f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
}

public val LucideIcons.All.CamcorderOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CamcorderOff: ImageVector
    @Composable get() = CamcorderOffDefinition.asImageVector()
