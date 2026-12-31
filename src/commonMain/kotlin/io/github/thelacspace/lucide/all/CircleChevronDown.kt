package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleChevronDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 10f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
            }
}

public val LucideIcons.All.CircleChevronDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleChevronDown: ImageVector
    @Composable get() = CircleChevronDownDefinition.asImageVector()


@Deprecated("Renamed to CircleChevronDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleChevronDownDefinition", "io.github.thelacspace.lucide.all.CircleChevronDownDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronDownCircleDefinition: LucideIconDefinition
    get() = CircleChevronDownDefinition

@Deprecated("Renamed to CircleChevronDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleChevronDown", "io.github.thelacspace.lucide.all.CircleChevronDown"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronDownCircle: ImageVector
    @Composable get() = CircleChevronDown
