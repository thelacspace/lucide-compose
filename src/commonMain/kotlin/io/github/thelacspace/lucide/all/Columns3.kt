package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Columns3") { strokeWidth ->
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
                moveTo(9f, 3f)
                verticalLineToRelative(18f)
            }
            lucidePath(strokeWidth) {
                moveTo(15f, 3f)
                verticalLineToRelative(18f)
            }
}

public val LucideIcons.All.Columns3Definition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Columns3: ImageVector
    @Composable get() = Columns3Definition.asImageVector()


@Deprecated("Renamed to Columns3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Columns3Definition", "io.github.thelacspace.lucide.all.Columns3Definition"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelsLeftRightDefinition: LucideIconDefinition
    get() = Columns3Definition

@Deprecated("Renamed to Columns3. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Columns3", "io.github.thelacspace.lucide.all.Columns3"), DeprecationLevel.WARNING)
public val LucideIcons.All.PanelsLeftRight: ImageVector
    @Composable get() = Columns3
