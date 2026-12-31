package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FaceNeutral") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 10f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 16f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 10f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.FaceNeutralDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FaceNeutral: ImageVector
    @Composable get() = FaceNeutralDefinition.asImageVector()


@Deprecated("Renamed to FaceNeutral. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceNeutralDefinition", "io.github.thelacspace.lucide.all.FaceNeutralDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MehDefinition: LucideIconDefinition
    get() = FaceNeutralDefinition

@Deprecated("Renamed to FaceNeutral. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceNeutral", "io.github.thelacspace.lucide.all.FaceNeutral"), DeprecationLevel.WARNING)
public val LucideIcons.All.Meh: ImageVector
    @Composable get() = FaceNeutral
