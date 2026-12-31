package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("OctagonX") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(15f, 9f)
                lineToRelative(-6f, 6f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.586f, 16.726f)
                arcTo(2f, 2f, 0f, false, true, 2f, 15.312f)
                verticalLineTo(8.688f)
                arcToRelative(2f, 2f, 0f, false, true, .586f, -1.414f)
                lineToRelative(4.688f, -4.688f)
                arcTo(2f, 2f, 0f, false, true, 8.688f, 2f)
                horizontalLineToRelative(6.624f)
                arcToRelative(2f, 2f, 0f, false, true, 1.414f, .586f)
                lineToRelative(4.688f, 4.688f)
                arcTo(2f, 2f, 0f, false, true, 22f, 8.688f)
                verticalLineToRelative(6.624f)
                arcToRelative(2f, 2f, 0f, false, true, -.586f, 1.414f)
                lineToRelative(-4.688f, 4.688f)
                arcToRelative(2f, 2f, 0f, false, true, -1.414f, .586f)
                horizontalLineTo(8.688f)
                arcToRelative(2f, 2f, 0f, false, true, -1.414f, -.586f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 9f)
                lineToRelative(6f, 6f)
            }
}

public val LucideIcons.All.OctagonXDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.OctagonX: ImageVector
    @Composable get() = OctagonXDefinition.asImageVector()


@Deprecated("Renamed to OctagonX. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("OctagonXDefinition", "io.github.thelacspace.lucide.all.OctagonXDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.XOctagonDefinition: LucideIconDefinition
    get() = OctagonXDefinition

@Deprecated("Renamed to OctagonX. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("OctagonX", "io.github.thelacspace.lucide.all.OctagonX"), DeprecationLevel.WARNING)
public val LucideIcons.All.XOctagon: ImageVector
    @Composable get() = OctagonX
