package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleChevronUp") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 14f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
            }
}

public val LucideIcons.All.CircleChevronUpDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleChevronUp: ImageVector
    @Composable get() = CircleChevronUpDefinition.asImageVector()


@Deprecated("Renamed to CircleChevronUp. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleChevronUpDefinition", "io.github.thelacspace.lucide.all.CircleChevronUpDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronUpCircleDefinition: LucideIconDefinition
    get() = CircleChevronUpDefinition

@Deprecated("Renamed to CircleChevronUp. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleChevronUp", "io.github.thelacspace.lucide.all.CircleChevronUp"), DeprecationLevel.WARNING)
public val LucideIcons.All.ChevronUpCircle: ImageVector
    @Composable get() = CircleChevronUp
