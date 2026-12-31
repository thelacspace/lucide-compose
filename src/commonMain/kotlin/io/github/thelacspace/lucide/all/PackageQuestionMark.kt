package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PackageQuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 22f)
                verticalLineTo(12f)
                lineToRelative(8.71f, -5f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 10.342f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                lineToRelative(-7f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 0f)
                lineToRelative(-7f, 4f)
                arcTo(2f, 2f, 0f, false, false, 3f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 1.73f)
                lineToRelative(7f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 0f)
                lineToRelative(2.33f, -1.332f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.29f, 7f)
                lineTo(12f, 12f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(7.5f, 4.27f)
                lineToRelative(9f, 5.15f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 18.5f)
                curveToRelative(.5f, -1f, 2f, -1f, 2f, -2.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 22f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.PackageQuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PackageQuestionMark: ImageVector
    @Composable get() = PackageQuestionMarkDefinition.asImageVector()
