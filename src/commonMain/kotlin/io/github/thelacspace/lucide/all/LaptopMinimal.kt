package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("LaptopMinimal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(5.0f, 4.0f)
                horizontalLineToRelative(14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, 2.0f)
                verticalLineToRelative(8.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, 2.0f)
                horizontalLineToRelative(-14.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, -2.0f, -2.0f)
                verticalLineToRelative(-8.0f)
                arcToRelative(2.0f, 2.0f, 0f, false, true, 2.0f, -2.0f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 20f)
                lineTo(22f, 20f)
            }
}

public val LucideIcons.All.LaptopMinimalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.LaptopMinimal: ImageVector
    @Composable get() = LaptopMinimalDefinition.asImageVector()


@Deprecated("Renamed to LaptopMinimal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LaptopMinimalDefinition", "io.github.thelacspace.lucide.all.LaptopMinimalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Laptop2Definition: LucideIconDefinition
    get() = LaptopMinimalDefinition

@Deprecated("Renamed to LaptopMinimal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("LaptopMinimal", "io.github.thelacspace.lucide.all.LaptopMinimal"), DeprecationLevel.WARNING)
public val LucideIcons.All.Laptop2: ImageVector
    @Composable get() = LaptopMinimal
