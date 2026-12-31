package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LoaderCircle") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(21f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, -6.219f, -8.56f)
            }
}

public val LucideIcons.All.LoaderCircleDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LoaderCircle: ImageVector
    @Composable get() = LoaderCircleDefinition.asImageVector()


@Deprecated("Renamed to LoaderCircle. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LoaderCircleDefinition", "io.github.thelacspace.lucide.all.LoaderCircleDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Loader2Definition: LucideIconDefinition
    get() = LoaderCircleDefinition

@Deprecated("Renamed to LoaderCircle. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LoaderCircle", "io.github.thelacspace.lucide.all.LoaderCircle"), DeprecationLevel.WARNING)
public val LucideIcons.All.Loader2: ImageVector
    @Composable get() = LoaderCircle
