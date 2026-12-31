package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("UsersRound") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(14f, 21f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 17f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                arcToRelative(4f, 4f, 0f, true, false, -3.2f, -6.4f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 11.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
}

public val LucideIcons.All.UsersRoundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.UsersRound: ImageVector
    @Composable get() = UsersRoundDefinition.asImageVector()


@Deprecated("Renamed to UsersRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("UsersRoundDefinition", "io.github.thelacspace.lucide.all.UsersRoundDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Users2Definition: LucideIconDefinition
    get() = UsersRoundDefinition

@Deprecated("Renamed to UsersRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("UsersRound", "io.github.thelacspace.lucide.all.UsersRound"), DeprecationLevel.WARNING)
public val LucideIcons.All.Users2: ImageVector
    @Composable get() = UsersRound
