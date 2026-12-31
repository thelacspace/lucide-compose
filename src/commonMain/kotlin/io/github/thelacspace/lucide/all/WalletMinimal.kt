package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("WalletMinimal") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(17f, 14f)
                horizontalLineToRelative(.01f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 7f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(14f)
            }
}

public val LucideIcons.All.WalletMinimalDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.WalletMinimal: ImageVector
    @Composable get() = WalletMinimalDefinition.asImageVector()


@Deprecated("Renamed to WalletMinimal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("WalletMinimalDefinition", "io.github.thelacspace.lucide.all.WalletMinimalDefinition"), DeprecationLevel.WARNING)
public val LucideIcons.All.Wallet2Definition: LucideIconDefinition
    get() = WalletMinimalDefinition

@Deprecated("Renamed to WalletMinimal. Compile error from 2027-06-30, removed from 2027-09-30.", ReplaceWith("WalletMinimal", "io.github.thelacspace.lucide.all.WalletMinimal"), DeprecationLevel.WARNING)
public val LucideIcons.All.Wallet2: ImageVector
    @Composable get() = WalletMinimal
