package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FaceAngry") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 12f)
                verticalLineToRelative(-1.584f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, -3f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 3f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 12f)
                verticalLineToRelative(-1.584f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 17f)
                arcToRelative(5f, 5f, 0f, false, true, 6.001f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.FaceAngryDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FaceAngry: ImageVector
    @Composable get() = FaceAngryDefinition.asImageVector()


@Deprecated("Renamed to FaceAngry. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceAngryDefinition", "io.github.thelacspace.lucide.all.FaceAngryDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AngryDefinition: LucideIconDefinition
    get() = FaceAngryDefinition

@Deprecated("Renamed to FaceAngry. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceAngry", "io.github.thelacspace.lucide.all.FaceAngry"), DeprecationLevel.WARNING)
public val LucideIcons.All.Angry: ImageVector
    @Composable get() = FaceAngry
