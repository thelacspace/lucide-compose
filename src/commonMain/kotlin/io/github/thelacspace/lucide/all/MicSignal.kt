package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MicSignal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 17f)
                verticalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 11f)
                arcToRelative(6f, 6f, 0f, false, false, -3f, -5.197f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 11f)
                arcToRelative(10f, 10f, 0f, false, true, 5f, -8.662f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 11f)
                arcToRelative(10f, 10f, 0f, false, false, -5f, -8.662f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 11f)
                arcToRelative(6f, 6f, 0f, false, true, 3f, -5.197f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 21f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(12.0f, 9.0f)
                horizontalLineToRelative(0.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(4.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-0.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-4.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.MicSignalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MicSignal: ImageVector
    @Composable get() = MicSignalDefinition.asImageVector()


@Deprecated("Renamed to MicSignal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MicSignalDefinition", "io.github.thelacspace.lucide.all.MicSignalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PodcastDefinition: LucideIconDefinition
    get() = MicSignalDefinition

@Deprecated("Renamed to MicSignal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MicSignal", "io.github.thelacspace.lucide.all.MicSignal"), DeprecationLevel.WARNING)
public val LucideIcons.All.Podcast: ImageVector
    @Composable get() = MicSignal
