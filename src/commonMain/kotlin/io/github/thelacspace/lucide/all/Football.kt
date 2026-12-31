package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Football") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(12f, 7.055f)
                lineToRelative(-4.703f, 3.417f)
                lineToRelative(-2.905f, -.944f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(15.651f, 21.312f)
                lineToRelative(1.051f, -2.84f)
                lineToRelative(-1.795f, -2.471f)
                lineToRelative(1.797f, -5.53f)
                lineTo(12f, 7.056f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16.702f, 18.472f)
                lineToRelative(3.026f, -.122f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16.704f, 10.472f)
                lineToRelative(2.905f, -.944f)
                lineToRelative(.819f, -2.915f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(19.609f, 9.528f)
                lineToRelative(2.376f, 1.877f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(3.573f, 6.612f)
                lineToRelative(.819f, 2.916f)
                lineToRelative(-2.376f, 1.877f)
            }
            lucidePath(strokeWidth) {
                moveTo(7.297f, 10.472f)
                lineTo(9.094f, 16f)
                horizontalLineToRelative(5.813f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(8.35f, 21.312f)
                lineToRelative(-1.052f, -2.84f)
                lineToRelative(-3.026f, -.122f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9.094f, 16f)
                lineToRelative(-1.796f, 2.472f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.48f, 2.32f)
                lineTo(12f, 4f)
                lineToRelative(2.52f, -1.68f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
            }
}

public val LucideIcons.All.FootballDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Football: ImageVector
    @Composable get() = FootballDefinition.asImageVector()
