package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleChevronLeft") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14f, 16f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.CircleChevronLeftDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleChevronLeft: ImageVector
    @Composable get() = CircleChevronLeftDefinition.asImageVector()


@Deprecated("Renamed to CircleChevronLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleChevronLeftDefinition", "io.github.thelacspace.lucide.all.CircleChevronLeftDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronLeftCircleDefinition: LucideIconDefinition
    get() = CircleChevronLeftDefinition

@Deprecated("Renamed to CircleChevronLeft. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleChevronLeft", "io.github.thelacspace.lucide.all.CircleChevronLeft"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronLeftCircle: ImageVector
    @Composable get() = CircleChevronLeft
