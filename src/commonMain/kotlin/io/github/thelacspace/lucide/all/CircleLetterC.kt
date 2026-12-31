package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleLetterC") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 9.354f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 5.292f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.CircleLetterCDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleLetterC: ImageVector
    @Composable get() = CircleLetterCDefinition.asImageVector()


@Deprecated("Renamed to CircleLetterC. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterCDefinition", "io.github.thelacspace.lucide.all.CircleLetterCDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CopyrightDefinition: LucideIconDefinition
    get() = CircleLetterCDefinition

@Deprecated("Renamed to CircleLetterC. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleLetterC", "io.github.thelacspace.lucide.all.CircleLetterC"), DeprecationLevel.WARNING)
public val LucideIcons.All.Copyright: ImageVector
    @Composable get() = CircleLetterC
