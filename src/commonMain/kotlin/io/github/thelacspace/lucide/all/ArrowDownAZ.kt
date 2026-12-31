package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ArrowDownAZ") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(3f, 16f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 20f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 8f)
                horizontalLineToRelative(-5f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 10f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 14f)
                horizontalLineToRelative(5f)
                lineToRelative(-5f, 6f)
                horizontalLineToRelative(5f)
            }
}

public val LucideIcons.All.ArrowDownAZDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ArrowDownAZ: ImageVector
    @Composable get() = ArrowDownAZDefinition.asImageVector()


@Deprecated("Renamed to ArrowDownAZ. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowDownAZDefinition", "io.github.thelacspace.lucide.all.ArrowDownAZDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownAzDefinition: LucideIconDefinition
    get() = ArrowDownAZDefinition

@Deprecated("Renamed to ArrowDownAZ. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ArrowDownAZ", "io.github.thelacspace.lucide.all.ArrowDownAZ"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownAz: ImageVector
    @Composable get() = ArrowDownAZ
