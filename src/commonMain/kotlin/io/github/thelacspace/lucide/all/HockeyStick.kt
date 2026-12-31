package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("HockeyStick") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(11f, 4f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, -2.025f, 2f, -4.5f, 2f)
                reflectiveCurveTo(2f, 9.1f, 2f, 8f)
                verticalLineTo(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(18.21f, 3.106f)
                arcToRelative(2f, 2f, 0f, false, true, 3.579f, 1.789f)
                lineToRelative(-6.895f, 13.789f)
                arcTo(6f, 6f, 0f, false, true, 9.529f, 22f)
                horizontalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(5.528f)
                arcToRelative(2f, 2f, 0f, false, false, 1.788f, -1.105f)
                close()
            }
            lucidePath(strokeWidth) {
                moveToRelative(18.59f, 11.295f)
                lineToRelative(-3.578f, -1.789f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20.79f, 6.895f)
                lineToRelative(-3.578f, -1.789f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 17f)
                verticalLineToRelative(5f)
            }
            lucidePath(strokeWidth) {
                moveTo(2.0f, 4.0f)
                arcToRelative(4.5f, 2.0f, 0f, true, false, 9.0f, 0f)
                arcToRelative(4.5f, 2.0f, 0f, true, false, -9.0f, 0f)
            }
}

public val LucideIcons.All.HockeyStickDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.HockeyStick: ImageVector
    @Composable get() = HockeyStickDefinition.asImageVector()


@Deprecated("Renamed to HockeyStick. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("HockeyStickDefinition", "io.github.thelacspace.lucide.all.HockeyStickDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.IceHockeyDefinition: LucideIconDefinition
    get() = HockeyStickDefinition

@Deprecated("Renamed to HockeyStick. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("HockeyStick", "io.github.thelacspace.lucide.all.HockeyStick"), DeprecationLevel.WARNING)
public val LucideIcons.All.IceHockey: ImageVector
    @Composable get() = HockeyStick
