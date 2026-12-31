package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TextWrap") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(16f, 16f)
                lineToRelative(-3f, 3f)
                lineToRelative(3f, 3f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 12f)
                horizontalLineToRelative(14.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 7f)
                horizontalLineTo(13f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 19f)
                horizontalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 5f)
                horizontalLineToRelative(18f)
            }
}

public val LucideIcons.All.TextWrapDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TextWrap: ImageVector
    @Composable get() = TextWrapDefinition.asImageVector()


@Deprecated("Renamed to TextWrap. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextWrapDefinition", "io.github.thelacspace.lucide.all.TextWrapDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.WrapTextDefinition: LucideIconDefinition
    get() = TextWrapDefinition

@Deprecated("Renamed to TextWrap. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TextWrap", "io.github.thelacspace.lucide.all.TextWrap"), DeprecationLevel.WARNING)
public val LucideIcons.All.WrapText: ImageVector
    @Composable get() = TextWrap
