package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TvMinimal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(7f, 21f)
                horizontalLineToRelative(10f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.0f, 3.0f)
                horizontalLineToRelative(16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-16.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-10.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
}

public val LucideIcons.All.TvMinimalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TvMinimal: ImageVector
    @Composable get() = TvMinimalDefinition.asImageVector()


@Deprecated("Renamed to TvMinimal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TvMinimalDefinition", "io.github.thelacspace.lucide.all.TvMinimalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Tv2Definition: LucideIconDefinition
    get() = TvMinimalDefinition

@Deprecated("Renamed to TvMinimal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("TvMinimal", "io.github.thelacspace.lucide.all.TvMinimal"), DeprecationLevel.WARNING)
public val LucideIcons.All.Tv2: ImageVector
    @Composable get() = TvMinimal
