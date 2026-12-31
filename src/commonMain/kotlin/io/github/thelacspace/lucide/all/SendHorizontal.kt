package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("SendHorizontal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(22f, 12f)
                horizontalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.1f, 5.43f)
                arcToRelative(1f, 1f, 0f, false, true, 1.28f, -1.35f)
                lineToRelative(17f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.84f)
                lineToRelative(-17f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.28f, -1.35f)
                lineToRelative(2.5f, -5.28f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -2.58f)
                close()
            }
}

public val LucideIcons.All.SendHorizontalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.SendHorizontal: ImageVector
    @Composable get() = SendHorizontalDefinition.asImageVector()


@Deprecated("Renamed to SendHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SendHorizontalDefinition", "io.github.thelacspace.lucide.all.SendHorizontalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.SendHorizonalDefinition: LucideIconDefinition
    get() = SendHorizontalDefinition

@Deprecated("Renamed to SendHorizontal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("SendHorizontal", "io.github.thelacspace.lucide.all.SendHorizontal"), DeprecationLevel.WARNING)
public val LucideIcons.All.SendHorizonal: ImageVector
    @Composable get() = SendHorizontal
