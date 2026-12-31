package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BadgeCheck") { strokeWidth ->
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
                moveToRelative(16f, 9f)
                lineToRelative(-5.5f, 5.5f)
                lineTo(8f, 12f)
            }
}

public val LucideIcons.All.BadgeCheckDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BadgeCheck: ImageVector
    @Composable get() = BadgeCheckDefinition.asImageVector()


@Deprecated("Renamed to BadgeCheck. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BadgeCheckDefinition", "io.github.thelacspace.lucide.all.BadgeCheckDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.VerifiedDefinition: LucideIconDefinition
    get() = BadgeCheckDefinition

@Deprecated("Renamed to BadgeCheck. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("BadgeCheck", "io.github.thelacspace.lucide.all.BadgeCheck"), DeprecationLevel.WARNING)
public val LucideIcons.All.Verified: ImageVector
    @Composable get() = BadgeCheck
