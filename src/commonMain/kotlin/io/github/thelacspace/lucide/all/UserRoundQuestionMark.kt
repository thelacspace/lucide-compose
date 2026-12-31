package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UserRoundQuestionMark") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(19.99f, 21f)
                horizontalLineTo(20f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 17.5f)
                curveToRelative(.5f, -1f, 2f, -1f, 2f, -2.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 1f)
            }
            lucidePath(strokeWidth) {
                moveTo(3f, 21f)
                arcToRelative(8f, 8f, 0f, false, true, 11.021f, -7.408f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.0f, 8.0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, -10.0f, 0f)
            }
}

public val LucideIcons.All.UserRoundQuestionMarkDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UserRoundQuestionMark: ImageVector
    @Composable get() = UserRoundQuestionMarkDefinition.asImageVector()
