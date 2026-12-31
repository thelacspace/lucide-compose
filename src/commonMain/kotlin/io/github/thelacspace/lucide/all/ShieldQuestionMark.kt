package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ShieldQuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20f, 13f)
                curveToRelative(0f, 5f, -3.5f, 7.5f, -7.66f, 8.95f)
                arcToRelative(1f, 1f, 0f, false, true, -.67f, -.01f)
                curveTo(7.5f, 20.5f, 4f, 18f, 4f, 13f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                curveToRelative(2f, 0f, 4.5f, -1.2f, 6.24f, -2.72f)
                arcToRelative(1.17f, 1.17f, 0f, false, true, 1.52f, 0f)
                curveTo(14.51f, 3.81f, 17f, 5f, 19f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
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

public val LucideIcons.All.ShieldQuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ShieldQuestionMark: ImageVector
    @Composable get() = ShieldQuestionMarkDefinition.asImageVector()


@Deprecated("Renamed to ShieldQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ShieldQuestionMarkDefinition", "io.github.thelacspace.lucide.all.ShieldQuestionMarkDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.ShieldQuestionDefinition: LucideIconDefinition
    get() = ShieldQuestionMarkDefinition

@Deprecated("Renamed to ShieldQuestionMark. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ShieldQuestionMark", "io.github.thelacspace.lucide.all.ShieldQuestionMark"), DeprecationLevel.WARNING)
public val LucideIcons.All.ShieldQuestion: ImageVector
    @Composable get() = ShieldQuestionMark
