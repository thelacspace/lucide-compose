package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WavesHorizontal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2f, 12f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 19f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 5f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
}

public val LucideIcons.All.WavesHorizontalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WavesHorizontal: ImageVector
    @Composable get() = WavesHorizontalDefinition.asImageVector()


@Deprecated("Renamed to WavesHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("WavesHorizontalDefinition", "io.github.thelacspace.lucide.all.WavesHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.WavesDefinition: LucideIconDefinition
    get() = WavesHorizontalDefinition

@Deprecated("Renamed to WavesHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("WavesHorizontal", "io.github.thelacspace.lucide.all.WavesHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.Waves: ImageVector
    @Composable get() = WavesHorizontal
