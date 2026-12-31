package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Grid3x3Off") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 9.344f)
                verticalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.414f, 20.414f)
                arcTo(2f, 2f, 0f, false, true, 19f, 21f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, .586f, -1.414f)
            }
            lucidePath(strokeWidth) {
                moveTo(20.656f, 15f)
                horizontalLineTo(21f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 9f)
                horizontalLineToRelative(-6.344f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 15f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(12f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.656f, 3f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10.343f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 3f)
                verticalLineToRelative(.344f)
            }
}

public val LucideIcons.All.Grid3x3OffDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Grid3x3Off: ImageVector
    @Composable get() = Grid3x3OffDefinition.asImageVector()


@Deprecated("Renamed to Grid3x3Off. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x3OffDefinition", "io.github.thelacspace.lucide.all.Grid3x3OffDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid3X3OffDefinition: LucideIconDefinition
    get() = Grid3x3OffDefinition

@Deprecated("Renamed to Grid3x3Off. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Grid3x3Off", "io.github.thelacspace.lucide.all.Grid3x3Off"), DeprecationLevel.WARNING)
public val LucideIcons.All.Grid3X3Off: ImageVector
    @Composable get() = Grid3x3Off
