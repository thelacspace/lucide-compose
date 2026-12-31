package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FaceExpressionless") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 10f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 10f)
                horizontalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 16f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.FaceExpressionlessDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FaceExpressionless: ImageVector
    @Composable get() = FaceExpressionlessDefinition.asImageVector()


@Deprecated("Renamed to FaceExpressionless. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceExpressionlessDefinition", "io.github.thelacspace.lucide.all.FaceExpressionlessDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AnnoyedDefinition: LucideIconDefinition
    get() = FaceExpressionlessDefinition

@Deprecated("Renamed to FaceExpressionless. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceExpressionless", "io.github.thelacspace.lucide.all.FaceExpressionless"), DeprecationLevel.WARNING)
public val LucideIcons.All.Annoyed: ImageVector
    @Composable get() = FaceExpressionless
