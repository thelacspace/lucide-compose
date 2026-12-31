package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BadgeQuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(3.85f, 8.62f)
                arcToRelative(4f, 4f, 0f, false, true, 4.78f, -4.77f)
                arcToRelative(4f, 4f, 0f, false, true, 6.74f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4.78f, 4.78f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 6.74f)
                arcToRelative(4f, 4f, 0f, false, true, -4.77f, 4.78f)
                arcToRelative(4f, 4f, 0f, false, true, -6.75f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4.78f, -4.77f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -6.76f)
            }
            lucidePath(strokeWidth) {
                moveTo(9f, 9.5f)
                arcToRelative(3f, 2.5f, 0f, false, true, 6f, 0f)
                curveToRelative(0f, 2f, -2f, 2f, -3f, 3.5f)
            }
            lucidePath(strokeWidth) {
                moveTo(12f, 17f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.BadgeQuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BadgeQuestionMark: ImageVector
    @Composable get() = BadgeQuestionMarkDefinition.asImageVector()


@Deprecated("Renamed to BadgeQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BadgeQuestionMarkDefinition", "io.github.thelacspace.lucide.all.BadgeQuestionMarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.BadgeHelpDefinition: LucideIconDefinition
    get() = BadgeQuestionMarkDefinition

@Deprecated("Renamed to BadgeQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BadgeQuestionMark", "io.github.thelacspace.lucide.all.BadgeQuestionMark"), DeprecationLevel.WARNING)
public val LucideIcons.All.BadgeHelp: ImageVector
    @Composable get() = BadgeQuestionMark
