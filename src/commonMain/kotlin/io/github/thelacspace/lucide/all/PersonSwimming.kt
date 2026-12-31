package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonSwimming") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(11f, 10f)
                lineToRelative(-4f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 15f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 20f)
                quadToRelative(2.5f, 2f, 5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
                reflectiveQuadToRelative(5f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 4f)
                reflectiveCurveToRelative(.17f, 4.706f, 5f, 6f)
                curveToRelative(.978f, .262f, 2.092f, .617f, 2.745f, 1f)
                curveTo(16.315f, 12.507f, 17f, 15f, 17f, 15f)
            }
            lucidePath(strokeWidth) {
                moveTo(13.914f, 6.414f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonSwimmingDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonSwimming: ImageVector
    @Composable get() = PersonSwimmingDefinition.asImageVector()
