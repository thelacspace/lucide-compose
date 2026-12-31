package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SearchPlus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 6f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 3f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.766f, 12.926f)
                arcToRelative(8f, 8f, 0f, true, true, -6.519f, -9.828f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(21f, 21f)
                lineToRelative(-4.34f, -4.34f)
            }
}

public val LucideIcons.All.SearchPlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SearchPlus: ImageVector
    @Composable get() = SearchPlusDefinition.asImageVector()
