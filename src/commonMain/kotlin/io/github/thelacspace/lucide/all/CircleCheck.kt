package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleCheck") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 9f)
                lineToRelative(-5.5f, 5.5f)
                lineTo(8f, 12f)
            }
}

public val LucideIcons.All.CircleCheckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleCheck: ImageVector
    @Composable get() = CircleCheckDefinition.asImageVector()


@Deprecated("Renamed to CircleCheck. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleCheckDefinition", "io.github.thelacspace.lucide.all.CircleCheckDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CheckCircle2Definition: LucideIconDefinition
    get() = CircleCheckDefinition

@Deprecated("Renamed to CircleCheck. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleCheck", "io.github.thelacspace.lucide.all.CircleCheck"), DeprecationLevel.WARNING)
public val LucideIcons.All.CheckCircle2: ImageVector
    @Composable get() = CircleCheck
