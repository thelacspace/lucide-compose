package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CirclePlus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 12f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(8f)
            }
}

public val LucideIcons.All.CirclePlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CirclePlus: ImageVector
    @Composable get() = CirclePlusDefinition.asImageVector()


@Deprecated("Renamed to CirclePlus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CirclePlusDefinition", "io.github.thelacspace.lucide.all.CirclePlusDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PlusCircleDefinition: LucideIconDefinition
    get() = CirclePlusDefinition

@Deprecated("Renamed to CirclePlus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CirclePlus", "io.github.thelacspace.lucide.all.CirclePlus"), DeprecationLevel.WARNING)
public val LucideIcons.All.PlusCircle: ImageVector
    @Composable get() = CirclePlus
