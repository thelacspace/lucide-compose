package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("CreditCardReader") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(15f, 16f)
                verticalLineToRelative(1f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.963f, 7.734f)
                arcTo(1f, 1f, 0f, false, false, 15.999f, 7f)
                horizontalLineTo(8.003f)
                arcToRelative(1f, 1f, 0f, false, false, -.964f, .734f)
                lineTo(4.073f, 18.467f)
                arcTo(2f, 2f, 0f, false, false, 6f, 21f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.927f, -2.532f)
                close()
            }
            lucidePath(strokeWidth) {
                moveTo(2.678f, 8.5f)
                arcTo(2f, 2f, 0f, false, true, 2f, 7f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -.676f, 1.499f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9f, 21f)
                lineToRelative(2f, -14f)
            }
}

public val LucideIcons.All.CreditCardReaderDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.CreditCardReader: ImageVector
    @Composable get() = CreditCardReaderDefinition.asImageVector()
