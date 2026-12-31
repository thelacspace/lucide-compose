package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("PersonsHoldingHands") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10f, 21f)
                lineToRelative(-.578f, -1.734f)
                arcTo(26.6f, 26.6f, 0f, false, false, 7f, 14f)
                arcToRelative(26.6f, 26.6f, 0f, false, false, -2.422f, 5.266f)
                lineTo(4f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(17f, 8f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(2f, 13f)
                reflectiveCurveToRelative(2.415f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 5f, 5f, 5f)
                reflectiveCurveToRelative(2.415f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 5f, 5f, 5f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20f, 21f)
                lineToRelative(-.578f, -1.734f)
                arcTo(26.6f, 26.6f, 0f, false, false, 17f, 14f)
                arcToRelative(26.6f, 26.6f, 0f, false, false, -2.422f, 5.266f)
                lineTo(14f, 21f)
            }
            lucidePath(strokeWidth) {
                moveTo(7f, 8f)
                verticalLineToRelative(6f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.0f, 4.0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, 2.0f, 0f)
                arcToRelative(1.0f, 1.0f, 0f, true, false, -2.0f, 0f)
            }
}

public val LucideIcons.All.PersonsHoldingHandsDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.PersonsHoldingHands: ImageVector
    @Composable get() = PersonsHoldingHandsDefinition.asImageVector()
