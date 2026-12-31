package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SearchExclamationPoint") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3.0f, 11.0f)
                arcToRelative(8.0f, 8.0f, 0f, true, false, 16.0f, 0f)
                arcToRelative(8.0f, 8.0f, 0f, true, false, -16.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21f, 21f)
                lineToRelative(-4.3f, -4.3f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 7f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(11f, 15f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.SearchExclamationPointDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SearchExclamationPoint: ImageVector
    @Composable get() = SearchExclamationPointDefinition.asImageVector()


@Deprecated("Renamed to SearchExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SearchExclamationPointDefinition", "io.github.thelacspace.lucide.all.SearchExclamationPointDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SearchAlertDefinition: LucideIconDefinition
    get() = SearchExclamationPointDefinition

@Deprecated("Renamed to SearchExclamationPoint. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SearchExclamationPoint", "io.github.thelacspace.lucide.all.SearchExclamationPoint"), DeprecationLevel.WARNING)
public val LucideIcons.All.SearchAlert: ImageVector
    @Composable get() = SearchExclamationPoint
