package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleArrowDown") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 12f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
            }
}

public val LucideIcons.All.CircleArrowDownDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleArrowDown: ImageVector
    @Composable get() = CircleArrowDownDefinition.asImageVector()


@Deprecated("Renamed to CircleArrowDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowDownDefinition", "io.github.thelacspace.lucide.all.CircleArrowDownDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownCircleDefinition: LucideIconDefinition
    get() = CircleArrowDownDefinition

@Deprecated("Renamed to CircleArrowDown. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleArrowDown", "io.github.thelacspace.lucide.all.CircleArrowDown"), DeprecationLevel.WARNING)
public val LucideIcons.All.ArrowDownCircle: ImageVector
    @Composable get() = CircleArrowDown
