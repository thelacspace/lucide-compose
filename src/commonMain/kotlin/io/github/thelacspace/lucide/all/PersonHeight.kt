package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonHeight") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 21f)
                lineToRelative(-.578f, -1.734f)
                arcTo(26.6f, 26.6f, 0f, false, false, 8f, 14f)
                arcToRelative(26.6f, 26.6f, 0f, false, false, -2.422f, 5.266f)
                lineTo(5f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 12f)
                horizontalLineToRelative(-4f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 16f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 20f)
                horizontalLineToRelative(-4f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 4f)
                horizontalLineToRelative(-4f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 8f)
                horizontalLineToRelative(-2f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 13f)
                reflectiveCurveToRelative(2.415f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 5f, 5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 8f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonHeightDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonHeight: ImageVector
    @Composable get() = PersonHeightDefinition.asImageVector()
