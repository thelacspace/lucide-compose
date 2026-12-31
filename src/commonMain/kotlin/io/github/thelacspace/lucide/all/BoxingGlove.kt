package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BoxingGlove") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 17f)
                horizontalLineToRelative(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.1f, 5.32f)
                curveToRelative(.501f, .132f, .9f, .554f, .9f, 1.072f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, .293f, -.707f)
                curveTo(20.293f, 16.293f, 21f, 14f, 21f, 12f)
                verticalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 7f)
                verticalLineToRelative(4f)
            }
}

public val LucideIcons.All.BoxingGloveDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BoxingGlove: ImageVector
    @Composable get() = BoxingGloveDefinition.asImageVector()
