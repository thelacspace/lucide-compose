package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UserRound") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(7.0f, 8.0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, 10.0f, 0f)
                arcToRelative(5.0f, 5.0f, 0f, true, false, -10.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(20f, 21f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
            }
}

public val LucideIcons.All.UserRoundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UserRound: ImageVector
    @Composable get() = UserRoundDefinition.asImageVector()


@Deprecated("Renamed to UserRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("UserRoundDefinition", "io.github.thelacspace.lucide.all.UserRoundDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.User2Definition: LucideIconDefinition
    get() = UserRoundDefinition

@Deprecated("Renamed to UserRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("UserRound", "io.github.thelacspace.lucide.all.UserRound"), DeprecationLevel.WARNING)
public val LucideIcons.All.User2: ImageVector
    @Composable get() = UserRound
