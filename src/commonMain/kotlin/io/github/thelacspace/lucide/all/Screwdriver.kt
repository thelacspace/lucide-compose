package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Screwdriver") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 7f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1f, 1f, 0f, false, false, .874f, -.515f)
                lineToRelative(1.25f, -2.253f)
                arcToRelative(1f, 1f, 0f, false, false, -.168f, -1.194f)
                lineToRelative(-.75f, -.747f)
                arcToRelative(1f, 1f, 0f, false, false, -1.041f, -.233f)
                lineToRelative(-2.4f, 1.318f)
                arcTo(1f, 1f, 0f, false, false, 17f, 4.25f)
                close()
                lineToRelative(-5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.648f, 11.351f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.703f, 0f)
                lineToRelative(1.295f, 1.297f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 0f, 1.704f)
                lineToRelative(-.312f, .312f)
                curveToRelative(-.264f, .264f, -.605f, .43f, -.94f, .595f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.135f, 1.136f)
                curveToRelative(-.166f, .335f, -.332f, .677f, -.597f, .94f)
                lineTo(5.623f, 21.38f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, -3.462f, -2.312f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, .46f, -.688f)
                lineToRelative(4.04f, -4.042f)
                curveToRelative(.264f, -.265f, .607f, -.432f, .943f, -.597f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.136f, -1.137f)
                curveToRelative(.166f, -.337f, .333f, -.68f, .598f, -.945f)
                close()
            }
}

public val LucideIcons.All.ScrewdriverDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Screwdriver: ImageVector
    @Composable get() = ScrewdriverDefinition.asImageVector()
