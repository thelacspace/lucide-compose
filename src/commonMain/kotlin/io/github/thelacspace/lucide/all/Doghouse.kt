package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Doghouse") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(2f, 9.718f)
                lineToRelative(8.82f, -6.333f)
                arcToRelative(2f, 2f, 0f, false, true, 2.36f, 0f)
                lineTo(22f, 9.718f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 8.282f)
                lineToRelative(-1.007f, 10.902f)
                arcTo(2f, 2f, 0f, false, true, 17f, 21f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -1.992f, -1.816f)
                lineTo(4f, 8.282f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.5f, 9.938f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 21f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(5f)
            }
}

public val LucideIcons.All.DoghouseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Doghouse: ImageVector
    @Composable get() = DoghouseDefinition.asImageVector()
