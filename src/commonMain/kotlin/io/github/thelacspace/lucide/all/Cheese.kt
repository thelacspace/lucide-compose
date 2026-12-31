package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Cheese") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 11f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 6f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.292f, 2.436f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, 1.463f, -.088f)
                lineToRelative(.278f, .13f)
                arcTo(10.33f, 10.33f, 0f, false, true, 22f, 11f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(.28f, .28f, 0f, false, true, -.265f, -.25f)
                arcToRelative(2f, 2f, 0f, false, false, -3.97f, 0f)
                arcToRelative(.28f, .28f, 0f, false, true, -.265f, .25f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-.75f)
                arcToRelative(.28f, .28f, 0f, false, true, .25f, -.265f)
                arcToRelative(2f, 2f, 0f, false, false, -.046f, -3.975f)
                arcToRelative(.21f, .21f, 0f, false, true, -.204f, -.214f)
                verticalLineToRelative(-2.678f)
                arcToRelative(2f, 2f, 0f, false, true, .952f, -1.703f)
                lineToRelative(6.062f, -3.732f)
                arcToRelative(.3f, .3f, 0f, false, true, .27f, -.002f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13f, 3.5f)
                lineToRelative(-.002f, -.104f)
                arcToRelative(.3f, .3f, 0f, false, true, .122f, -.24f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 11f)
                horizontalLineToRelative(-8f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 11f)
                horizontalLineTo(2f)
            }
}

public val LucideIcons.All.CheeseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Cheese: ImageVector
    @Composable get() = CheeseDefinition.asImageVector()
