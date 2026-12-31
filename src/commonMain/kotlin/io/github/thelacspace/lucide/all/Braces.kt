package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Braces") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(8f, 3f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, .9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(16f, 21f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, .9f, -2f, 2f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
            }
}

public val LucideIcons.All.BracesDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Braces: ImageVector
    @Composable get() = BracesDefinition.asImageVector()


@Deprecated("Renamed to Braces. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BracesDefinition", "io.github.thelacspace.lucide.all.BracesDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CurlyBracesDefinition: LucideIconDefinition
    get() = BracesDefinition

@Deprecated("Renamed to Braces. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("Braces", "io.github.thelacspace.lucide.all.Braces"), DeprecationLevel.WARNING)
public val LucideIcons.All.CurlyBraces: ImageVector
    @Composable get() = Braces
