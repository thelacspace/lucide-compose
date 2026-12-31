package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("DatabaseX") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(17f, 17f)
                lineToRelative(5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(19.323f, 13.744f)
                arcTo(9f, 3f, 0f, false, false, 21f, 12f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 13.127f)
                verticalLineTo(5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 17f)
                lineToRelative(-5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                arcToRelative(9f, 3f, 0f, false, false, 10.563f, 2.954f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(9f, 3f, 0f, false, false, 10f, 2.981f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.0f, 5.0f)
                arcToRelative(9.0f, 3.0f, 0f, true, false, 18.0f, 0f)
                arcToRelative(9.0f, 3.0f, 0f, true, false, -18.0f, 0f)
            }
}

public val LucideIcons.All.DatabaseXDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.DatabaseX: ImageVector
    @Composable get() = DatabaseXDefinition.asImageVector()
