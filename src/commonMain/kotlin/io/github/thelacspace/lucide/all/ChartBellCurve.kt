package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ChartBellCurve") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3f, 3f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 16f)
                curveToRelative(3.5f, 0f, 2.5f, -10f, 6f, -10f)
                reflectiveCurveToRelative(2.5f, 10f, 6f, 10f)
            }
}

public val LucideIcons.All.ChartBellCurveDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ChartBellCurve: ImageVector
    @Composable get() = ChartBellCurveDefinition.asImageVector()
