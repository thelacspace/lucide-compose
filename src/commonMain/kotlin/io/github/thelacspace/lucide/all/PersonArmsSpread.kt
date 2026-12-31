package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonArmsSpread") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 8f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(16f, 21f)
                lineToRelative(-.59f, -1.27f)
                arcTo(32.6f, 32.6f, 0f, false, false, 12f, 14f)
                arcToRelative(32.6f, 32.6f, 0f, false, false, -3.41f, 5.73f)
                lineTo(8f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 6f)
                reflectiveCurveToRelative(3.5f, 2f, 7f, 2f)
                reflectiveCurveToRelative(7f, -2f, 7f, -2f)
            }
            lucidePath(strokeWidth) {
                moveTo(11.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonArmsSpreadDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonArmsSpread: ImageVector
    @Composable get() = PersonArmsSpreadDefinition.asImageVector()


@Deprecated("Renamed to PersonArmsSpread. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PersonArmsSpreadDefinition", "io.github.thelacspace.lucide.all.PersonArmsSpreadDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PersonStandingDefinition: LucideIconDefinition
    get() = PersonArmsSpreadDefinition

@Deprecated("Renamed to PersonArmsSpread. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("PersonArmsSpread", "io.github.thelacspace.lucide.all.PersonArmsSpread"), DeprecationLevel.WARNING)
public val LucideIcons.All.PersonStanding: ImageVector
    @Composable get() = PersonArmsSpread
