package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Faucet") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10.083f, 5.428f)
                lineTo(5.57f, 4.083f)
                arcToRelative(2f, 2f, 0f, true, false, .001f, 3.834f)
                lineToRelative(4.512f, -1.345f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.917f, 5.428f)
                lineToRelative(4.511f, -1.345f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 3.834f)
                lineToRelative(-4.51f, -1.345f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 17f)
                verticalLineToRelative(-4.006f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 11f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, .994f)
                horizontalLineToRelative(-2.539f)
                arcToRelative(4f, 4f, 0f, false, false, -6.915f, -.012f)
                lineTo(7f, 13f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, .995f, -1f)
                lineToRelative(1.552f, .018f)
                arcToRelative(4f, 4f, 0f, false, false, 6.907f, 0f)
                lineTo(18f, 17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(10.0f, 6.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.FaucetDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Faucet: ImageVector
    @Composable get() = FaucetDefinition.asImageVector()
