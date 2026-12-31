package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MouthOff") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.074f, 7.417f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 2.989f, .099f)
                curveToRelative(1.829f, 1.36f, 3.053f, 2.076f, 5.479f, 3.644f)
                arcToRelative(1f, 1f, 0f, false, true, .308f, 1.368f)
                arcToRelative(11.6f, 11.6f, 0f, false, true, -1.617f, 2.05f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                arcToRelative(50.5f, 50.5f, 0f, false, false, 10.99f, .99f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(51f, 51f, 0f, false, true, -3.734f, .61f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.695f, 7.695f)
                curveToRelative(-1.7f, 1.247f, -2.92f, 1.967f, -5.238f, 3.464f)
                arcToRelative(1f, 1f, 0f, false, false, -.307f, 1.369f)
                arcToRelative(11.6f, 11.6f, 0f, false, false, 14.766f, 4.388f)
            }
}

public val LucideIcons.All.MouthOffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MouthOff: ImageVector
    @Composable get() = MouthOffDefinition.asImageVector()
