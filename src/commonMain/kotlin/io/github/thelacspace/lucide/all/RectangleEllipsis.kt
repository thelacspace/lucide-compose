package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("RectangleEllipsis") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4.0f, 6.0f)
                horizontalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(8.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-8.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 12f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 12f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.RectangleEllipsisDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.RectangleEllipsis: ImageVector
    @Composable get() = RectangleEllipsisDefinition.asImageVector()


@Deprecated("Renamed to RectangleEllipsis. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("RectangleEllipsisDefinition", "io.github.thelacspace.lucide.all.RectangleEllipsisDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.FormInputDefinition: LucideIconDefinition
    get() = RectangleEllipsisDefinition

@Deprecated("Renamed to RectangleEllipsis. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("RectangleEllipsis", "io.github.thelacspace.lucide.all.RectangleEllipsis"), DeprecationLevel.WARNING)
public val LucideIcons.All.FormInput: ImageVector
    @Composable get() = RectangleEllipsis
