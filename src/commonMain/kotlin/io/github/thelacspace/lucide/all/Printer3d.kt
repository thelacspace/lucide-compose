package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Printer3d") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(10f, 11f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 20f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 20f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 22f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 8f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.635f, 10.093f)
                arcTo(2f, 2f, 0f, false, true, 8f, 8.631f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -.293f, .707f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.414f, 0f)
                close()
            }
}

public val LucideIcons.All.Printer3dDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Printer3d: ImageVector
    @Composable get() = Printer3dDefinition.asImageVector()


@Deprecated("Renamed to Printer3d. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Printer3dDefinition", "io.github.thelacspace.lucide.all.Printer3dDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Printer3DDefinition: LucideIconDefinition
    get() = Printer3dDefinition

@Deprecated("Renamed to Printer3d. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Printer3d", "io.github.thelacspace.lucide.all.Printer3d"), DeprecationLevel.WARNING)
public val LucideIcons.All.Printer3D: ImageVector
    @Composable get() = Printer3d
