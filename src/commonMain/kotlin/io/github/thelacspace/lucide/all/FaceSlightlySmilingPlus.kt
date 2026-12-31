package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("FaceSlightlySmilingPlus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(13.267f, 2.08f)
                arcToRelative(10f, 10f, 0f, true, false, 8.653f, 8.653f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 10f)
                verticalLineTo(9f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 5f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.472f, 15f)
                arcToRelative(6f, 6f, 0f, false, true, -8.943f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(19f, 2f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 10f)
                verticalLineTo(9f)
            }
}

public val LucideIcons.All.FaceSlightlySmilingPlusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.FaceSlightlySmilingPlus: ImageVector
    @Composable get() = FaceSlightlySmilingPlusDefinition.asImageVector()


@Deprecated("Renamed to FaceSlightlySmilingPlus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceSlightlySmilingPlusDefinition", "io.github.thelacspace.lucide.all.FaceSlightlySmilingPlusDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SmilePlusDefinition: LucideIconDefinition
    get() = FaceSlightlySmilingPlusDefinition

@Deprecated("Renamed to FaceSlightlySmilingPlus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("FaceSlightlySmilingPlus", "io.github.thelacspace.lucide.all.FaceSlightlySmilingPlus"), DeprecationLevel.WARNING)
public val LucideIcons.All.SmilePlus: ImageVector
    @Composable get() = FaceSlightlySmilingPlus
