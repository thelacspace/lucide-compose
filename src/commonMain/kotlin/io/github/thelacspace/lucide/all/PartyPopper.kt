package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PartyPopper") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 2.015f)
                arcToRelative(3f, 3f, 0f, false, true, .836f, 3.216f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.53f, 8.849f)
                curveToRelative(0f, -.798f, .37f, -1.596f, 1.755f, -1.596f)
                curveToRelative(1.126f, 0f, 1.855f, -.515f, 1.855f, -1.684f)
                curveTo(18.153f, 2.948f, 20.6f, 2f, 22f, 2f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 2f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 16f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 11.764f)
                arcToRelative(3f, 3f, 0f, false, false, -4.246f, .247f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 7f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.828f, 15.828f)
                lineTo(8.13f, 20.13f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(5.46f, 11.462f)
                lineToRelative(7.001f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 3f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.591f, 8.465f)
                arcToRelative(1f, 1f, 0f, false, true, 1.585f, -.249f)
                lineToRelative(7.595f, 7.454f)
                arcToRelative(1f, 1f, 0f, false, true, -.341f, 1.646f)
                lineToRelative(-12.134f, 4.68f)
                arcTo(1f, 1f, 0f, false, true, 2f, 20.713f)
                lineTo(6.54f, 8.579f)
                close()
            }
}

public val LucideIcons.All.PartyPopperDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PartyPopper: ImageVector
    @Composable get() = PartyPopperDefinition.asImageVector()
