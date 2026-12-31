package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FileDatabase") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(5f, 2f, 0f, false, true, -10f, 0f)
                verticalLineToRelative(-8f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 16f)
                arcToRelative(5f, 2f, 0f, false, true, -10f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(14f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 6.3f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 1.706f, .706f)
                lineToRelative(3.588f, 3.588f)
                arcTo(2.4f, 2.4f, 0f, false, true, 20f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2.43f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(5.0f, 2.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 2.0f, 0f, true, false, -10.0f, 0f)
            }
}

public val LucideIcons.All.FileDatabaseDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FileDatabase: ImageVector
    @Composable get() = FileDatabaseDefinition.asImageVector()
