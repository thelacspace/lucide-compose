package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TramFront") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(6.0f, 3.0f)
                horizontalLineToRelative(12.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(12.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-12.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-12.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(4f, 11f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 3f)
                verticalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8f, 19f)
                lineToRelative(-2f, 3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(18f, 22f)
                lineToRelative(-2f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 15f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 15f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.TramFrontDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TramFront: ImageVector
    @Composable get() = TramFrontDefinition.asImageVector()


@Deprecated("Renamed to TramFront. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TramFrontDefinition", "io.github.thelacspace.lucide.all.TramFrontDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.TrainDefinition: LucideIconDefinition
    get() = TramFrontDefinition

@Deprecated("Renamed to TramFront. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TramFront", "io.github.thelacspace.lucide.all.TramFront"), DeprecationLevel.WARNING)
public val LucideIcons.All.Train: ImageVector
    @Composable get() = TramFront
