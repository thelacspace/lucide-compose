package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CalendarRss") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13f, 13f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 17f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
            }
            lucidePath(strokeWidth) {
                moveTo(13f, 21f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 2f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 12.05f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 9f)
                horizontalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 2f)
                verticalLineToRelative(3f)
            }
}

public val LucideIcons.All.CalendarRssDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CalendarRss: ImageVector
    @Composable get() = CalendarRssDefinition.asImageVector()
