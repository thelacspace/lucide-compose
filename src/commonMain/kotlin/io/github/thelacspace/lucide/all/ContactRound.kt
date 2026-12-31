package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("ContactRound") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(16f, 2f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.915f, 21f)
                arcToRelative(6f, 6f, 0f, true, false, -12f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(8f, 2f)
                verticalLineToRelative(2f)
            }
            lucidePath(strokeWidth) {
                moveTo(8.0f, 11.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(5.0f, 3.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.ContactRoundDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.ContactRound: ImageVector
    @Composable get() = ContactRoundDefinition.asImageVector()


@Deprecated("Renamed to ContactRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ContactRoundDefinition", "io.github.thelacspace.lucide.all.ContactRoundDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Contact2Definition: LucideIconDefinition
    get() = ContactRoundDefinition

@Deprecated("Renamed to ContactRound. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("ContactRound", "io.github.thelacspace.lucide.all.ContactRound"), DeprecationLevel.WARNING)
public val LucideIcons.All.Contact2: ImageVector
    @Composable get() = ContactRound
