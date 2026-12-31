package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("Certificate") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(12f, 10f)
                horizontalLineTo(6f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(20.69f, 15.479f)
                lineToRelative(1.29f, 4.88f)
                arcToRelative(.5f, .5f, 0f, false, true, -.698f, .591f)
                lineToRelative(-1.843f, -.849f)
                arcToRelative(1f, 1f, 0f, false, false, -.879f, .001f)
                lineToRelative(-1.846f, .85f)
                arcToRelative(.5f, .5f, 0f, false, true, -.692f, -.593f)
                lineToRelative(1.29f, -4.88f)
            }
            lucidePath(strokeWidth) {
                moveTo(22f, 6.675f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(8f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 14f)
                horizontalLineToRelative(4f)
            }
            lucidePath(strokeWidth) {
                moveTo(16.0f, 13.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.CertificateDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.Certificate: ImageVector
    @Composable get() = CertificateDefinition.asImageVector()
