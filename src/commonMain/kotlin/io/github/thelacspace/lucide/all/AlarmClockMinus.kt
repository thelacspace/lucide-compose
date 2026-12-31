package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("AlarmClockMinus") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(4.0f, 13.0f)
                arcToRelative(8.0f, 8.0f, 0f, true, false, 16.0f, 0f)
                arcToRelative(8.0f, 8.0f, 0f, true, false, -16.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(5f, 3f)
                lineTo(2f, 6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 6f)
                lineToRelative(-3f, -3f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.38f, 18.7f)
                lineTo(4f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.64f, 18.67f)
                lineTo(20f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 13f)
                horizontalLineToRelative(6f)
            }
}

public val LucideIcons.All.AlarmClockMinusDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.AlarmClockMinus: ImageVector
    @Composable get() = AlarmClockMinusDefinition.asImageVector()


@Deprecated("Renamed to AlarmClockMinus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("AlarmClockMinusDefinition", "io.github.thelacspace.lucide.all.AlarmClockMinusDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlarmMinusDefinition: LucideIconDefinition
    get() = AlarmClockMinusDefinition

@Deprecated("Renamed to AlarmClockMinus. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("AlarmClockMinus", "io.github.thelacspace.lucide.all.AlarmClockMinus"), DeprecationLevel.WARNING)
public val LucideIcons.All.AlarmMinus: ImageVector
    @Composable get() = AlarmClockMinus
