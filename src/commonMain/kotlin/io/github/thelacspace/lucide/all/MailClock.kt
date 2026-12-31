package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MailClock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 15.5f)
                verticalLineToRelative(1.7f)
                lineToRelative(1f, .625f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 7f)
                lineToRelative(-2.244f, 1.43f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 9.516f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(4.512f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.62f, 11.848f)
                lineTo(2f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.0f, 17.0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, -10.0f, 0f)
            }
}

public val LucideIcons.All.MailClockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MailClock: ImageVector
    @Composable get() = MailClockDefinition.asImageVector()
