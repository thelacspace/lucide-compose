package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Rows3") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.0f, 3.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 9f)
                horizontalLineTo(3f)
            }
            lucidePath(strokeWidth) {
                moveTo(21f, 15f)
                horizontalLineTo(3f)
            }
}

public val LucideIcons.All.Rows3Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Rows3: ImageVector
    @Composable get() = Rows3Definition.asImageVector()


@Deprecated("Renamed to Rows3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Rows3Definition", "io.github.thelacspace.lucide.all.Rows3Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelsTopBottomDefinition: LucideIconDefinition
    get() = Rows3Definition

@Deprecated("Renamed to Rows3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Rows3", "io.github.thelacspace.lucide.all.Rows3"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelsTopBottom: ImageVector
    @Composable get() = Rows3
