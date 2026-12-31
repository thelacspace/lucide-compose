package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Screw") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 9f)
                verticalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 13f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.5f, 10.5f)
                lineTo(5.706f, 21.294f)
                arcTo(2.4f, 2.4f, 0f, false, true, 4.002f, 22f)
                horizontalLineTo(2.5f)
                arcToRelative(.5f, .5f, 0f, false, true, -.5f, -.5f)
                verticalLineToRelative(-1.502f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, .706f, -1.704f)
                lineTo(13.5f, 7.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.819f, 11.575f)
                arcToRelative(6f, 6f, 0f, false, false, .969f, -5.162f)
                arcToRelative(.6f, .6f, 0f, false, false, -.981f, -.219f)
                lineToRelative(-.455f, .454f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.704f, 0f)
                lineToRelative(-1.296f, -1.296f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 0f, -1.704f)
                lineToRelative(.454f, -.453f)
                arcToRelative(.595f, .595f, 0f, false, false, -.219f, -.98f)
                arcToRelative(6f, 6f, 0f, false, false, -5.162f, .967f)
                arcToRelative(2f, 2f, 0f, false, false, -.222f, 3.019f)
                lineToRelative(5.596f, 5.597f)
                arcToRelative(2f, 2f, 0f, false, false, 3.02f, -.222f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 13f)
                verticalLineToRelative(8f)
            }
}

public val LucideIcons.All.ScrewDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Screw: ImageVector
    @Composable get() = ScrewDefinition.asImageVector()
