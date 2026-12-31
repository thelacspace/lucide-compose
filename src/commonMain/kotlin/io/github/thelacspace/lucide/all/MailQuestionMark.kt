package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("MailQuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(22f, 10.35f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(12.3f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(22f, 7f)
                lineToRelative(-8.97f, 5.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.06f, 0f)
                lineTo(2f, 7f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 18.5f)
                curveToRelative(.5f, -1f, 2f, -1f, 2f, -2.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 22f)
                horizontalLineToRelative(.01f)
            }
}

public val LucideIcons.All.MailQuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.MailQuestionMark: ImageVector
    @Composable get() = MailQuestionMarkDefinition.asImageVector()


@Deprecated("Renamed to MailQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MailQuestionMarkDefinition", "io.github.thelacspace.lucide.all.MailQuestionMarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.MailQuestionDefinition: LucideIconDefinition
    get() = MailQuestionMarkDefinition

@Deprecated("Renamed to MailQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("MailQuestionMark", "io.github.thelacspace.lucide.all.MailQuestionMark"), DeprecationLevel.WARNING)
public val LucideIcons.All.MailQuestion: ImageVector
    @Composable get() = MailQuestionMark
