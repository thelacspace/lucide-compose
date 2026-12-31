package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Houses") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12.681f, 4.24f)
                lineToRelative(.834f, -.715f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 1.88f, 0f)
                lineToRelative(5.09f, 4.364f)
                arcTo(1.45f, 1.45f, 0f, false, true, 21f, 9f)
                verticalLineToRelative(6.546f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, -1f, 1.381f)
            }
            lucidePath(strokeWidth) {
                moveTo(15.485f, 11.889f)
                arcTo(1.45f, 1.45f, 0f, false, true, 16f, 13f)
                verticalLineToRelative(6.546f)
                arcTo(1.454f, 1.454f, 0f, false, true, 14.546f, 21f)
                horizontalLineTo(4.364f)
                arcToRelative(1.454f, 1.454f, 0f, false, true, -1.454f, -1.454f)
                verticalLineTo(13f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, .515f, -1.111f)
                lineToRelative(5.09f, -4.364f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 1.88f, 0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7.41f, 20.546f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
            }
}

public val LucideIcons.All.HousesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Houses: ImageVector
    @Composable get() = HousesDefinition.asImageVector()
