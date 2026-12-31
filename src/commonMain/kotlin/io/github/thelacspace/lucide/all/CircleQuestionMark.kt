package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CircleQuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(2.0f, 12.0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, 20.0f, 0f)
                arcToRelative(10.0f, 10.0f, 0f, true, false, -20.0f, 0f)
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

public val LucideIcons.All.CircleQuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CircleQuestionMark: ImageVector
    @Composable get() = CircleQuestionMarkDefinition.asImageVector()


@Deprecated("Renamed to CircleQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleQuestionMarkDefinition", "io.github.thelacspace.lucide.all.CircleQuestionMarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleHelpDefinition: LucideIconDefinition
    get() = CircleQuestionMarkDefinition

@Deprecated("Renamed to CircleQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleQuestionMark", "io.github.thelacspace.lucide.all.CircleQuestionMark"), DeprecationLevel.WARNING)
public val LucideIcons.All.CircleHelp: ImageVector
    @Composable get() = CircleQuestionMark


@Deprecated("Renamed to CircleQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleQuestionMarkDefinition", "io.github.thelacspace.lucide.all.CircleQuestionMarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.HelpCircleDefinition: LucideIconDefinition
    get() = CircleQuestionMarkDefinition

@Deprecated("Renamed to CircleQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("CircleQuestionMark", "io.github.thelacspace.lucide.all.CircleQuestionMark"), DeprecationLevel.WARNING)
public val LucideIcons.All.HelpCircle: ImageVector
    @Composable get() = CircleQuestionMark
