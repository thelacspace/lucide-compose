package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HouseCrackGround") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12f, 16f)
                lineToRelative(-2.766f, 1.76f)
                arcToRelative(.5f, .5f, 0f, false, false, -.067f, .793f)
                lineToRelative(1.625f, 1.464f)
                arcToRelative(.5f, .5f, 0f, false, true, -.051f, .784f)
                lineTo(9f, 22f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(12.961f, 16.32f)
                lineToRelative(1.215f, -4.534f)
                arcToRelative(1f, 1f, 0f, false, false, -.709f, -1.228f)
                lineToRelative(-1.936f, -.52f)
                arcToRelative(1f, 1f, 0f, false, false, -1.227f, .71f)
                lineToRelative(-1.15f, 4.303f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.084f, 17.34f)
                arcToRelative(2f, 2f, 0f, false, true, -1.158f, -.032f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18.213f, 17.033f)
                lineToRelative(1.851f, -6.914f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -.232f, -1.331f)
                lineTo(15.657f, 2.68f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -2.002f, -.538f)
                lineToRelative(-6.667f, 3.2f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -.865f, 1.036f)
                lineTo(3.816f, 15f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 15f)
                horizontalLineToRelative(6.838f)
                arcToRelative(1f, 1f, 0f, false, true, .316f, .051f)
                lineToRelative(6.772f, 2.257f)
                arcToRelative(2f, 2f, 0f, false, false, 1.158f, .033f)
                lineTo(22f, 16f)
            }
}

public val LucideIcons.All.HouseCrackGroundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HouseCrackGround: ImageVector
    @Composable get() = HouseCrackGroundDefinition.asImageVector()
