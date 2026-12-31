package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WifiLock") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 8.82f)
                arcToRelative(15f, 15f, 0f, false, true, 20f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 16f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 12.859f)
                arcToRelative(10f, 10f, 0f, false, true, 8.436f, -2.756f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.5f, 16.429f)
                arcToRelative(5f, 5f, 0f, false, true, 1.794f, -1.13f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.0f, 16.0f)
                horizontalLineToRelative(6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, 1.0f)
                verticalLineToRelative(3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, 1.0f)
                horizontalLineToRelative(-6.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, -1.0f, -1.0f)
                verticalLineToRelative(-3.0f)
                arcToRelative(1.0f, 1.0f, 0f, false, true, 1.0f, -1.0f)
                close()
            }
}

public val LucideIcons.All.WifiLockDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WifiLock: ImageVector
    @Composable get() = WifiLockDefinition.asImageVector()
