package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FaceSlightlySmiling") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 10f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.472f, 15f)
                arcToRelative(6f, 6f, 0f, false, true, -8.943f, 0f)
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

public val LucideIcons.All.FaceSlightlySmilingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FaceSlightlySmiling: ImageVector
    @Composable get() = FaceSlightlySmilingDefinition.asImageVector()


@Deprecated("Renamed to FaceSlightlySmiling. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceSlightlySmilingDefinition", "io.github.thelacspace.lucide.all.FaceSlightlySmilingDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SmileDefinition: LucideIconDefinition
    get() = FaceSlightlySmilingDefinition

@Deprecated("Renamed to FaceSlightlySmiling. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceSlightlySmiling", "io.github.thelacspace.lucide.all.FaceSlightlySmiling"), DeprecationLevel.WARNING)
public val LucideIcons.All.Smile: ImageVector
    @Composable get() = FaceSlightlySmiling
