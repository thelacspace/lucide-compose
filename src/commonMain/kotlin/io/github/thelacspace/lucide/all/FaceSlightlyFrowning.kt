package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FaceSlightlyFrowning") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 10f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 10f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 16f)
                arcToRelative(5f, 5f, 0f, false, true, 6f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.FaceSlightlyFrowningDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FaceSlightlyFrowning: ImageVector
    @Composable get() = FaceSlightlyFrowningDefinition.asImageVector()


@Deprecated("Renamed to FaceSlightlyFrowning. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceSlightlyFrowningDefinition", "io.github.thelacspace.lucide.all.FaceSlightlyFrowningDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.FrownDefinition: LucideIconDefinition
    get() = FaceSlightlyFrowningDefinition

@Deprecated("Renamed to FaceSlightlyFrowning. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceSlightlyFrowning", "io.github.thelacspace.lucide.all.FaceSlightlyFrowning"), DeprecationLevel.WARNING)
public val LucideIcons.All.Frown: ImageVector
    @Composable get() = FaceSlightlyFrowning
