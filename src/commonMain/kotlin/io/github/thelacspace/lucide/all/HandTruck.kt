package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HandTruck") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(15.614f, 7.108f)
                lineToRelative(-2.115f, -4.53f)
                arcToRelative(1f, 1f, 0f, false, false, -1.329f, -.484f)
                lineToRelative(-2.3f, 1.073f)
                arcToRelative(1f, 1f, 0f, false, false, -.484f, 1.33f)
                lineToRelative(4.783f, 10.247f)
                arcToRelative(1f, 1f, 0f, false, false, 1.329f, .483f)
                lineToRelative(5.925f, -2.765f)
                arcToRelative(1f, 1f, 0f, false, false, .483f, -1.329f)
                lineToRelative(-2.245f, -4.81f)
                arcToRelative(1f, 1f, 0f, false, false, -1.329f, -.484f)
                lineToRelative(-6.831f, 3.188f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 3.268f)
                arcToRelative(2f, 2f, 0f, false, true, 2.812f, .886f)
                lineToRelative(7f, 15f)
                arcToRelative(2f, 2f, 0f, false, false, 2.659f, .967f)
                lineTo(20f, 17.54f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 20.0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, 4.0f, 0f)
                arcToRelative(2.0f, 2.0f, 0f, true, false, -4.0f, 0f)
            }
}

public val LucideIcons.All.HandTruckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HandTruck: ImageVector
    @Composable get() = HandTruckDefinition.asImageVector()
