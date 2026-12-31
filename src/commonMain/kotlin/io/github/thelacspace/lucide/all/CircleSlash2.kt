package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleSlash2") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 2f)
                lineTo(2f, 22f)
            }
}

public val LucideIcons.All.CircleSlash2Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleSlash2: ImageVector
    @Composable get() = CircleSlash2Definition.asImageVector()


@Deprecated("Renamed to CircleSlash2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleSlash2Definition", "io.github.thelacspace.lucide.all.CircleSlash2Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleSlashedDefinition: LucideIconDefinition
    get() = CircleSlash2Definition

@Deprecated("Renamed to CircleSlash2. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleSlash2", "io.github.thelacspace.lucide.all.CircleSlash2"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleSlashed: ImageVector
    @Composable get() = CircleSlash2
