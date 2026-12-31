package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("BrainCog") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveToRelative(10.852f, 14.772f)
                lineToRelative(-.383f, .923f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(10.852f, 9.228f)
                lineToRelative(-.383f, -.923f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.148f, 14.772f)
                lineToRelative(.382f, .924f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(13.53f, 8.305f)
                lineToRelative(-.382f, .923f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14.772f, 10.852f)
                lineToRelative(.923f, -.383f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(14.772f, 13.148f)
                lineToRelative(.923f, .383f)
            }
            lucidePath(strokeWidth) {
                moveTo(17.997f, 5.125f)
                arcToRelative(4f, 4f, 0f, false, true, 2.526f, 5.77f)
            }
            lucidePath(strokeWidth) {
                moveTo(18f, 18f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, -7.464f)
            }
            lucidePath(strokeWidth) {
                moveTo(4.033f, 17.483f)
                arcTo(4f, 4f, 0f, false, false, 11.46f, 20f)
                curveToRelative(.184f, -.31f, .896f, -.31f, 1.076f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 7.43f, -2.517f)
            }
            lucidePath(strokeWidth) {
                moveTo(6f, 18f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -7.464f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.002f, 5.125f)
                arcToRelative(4f, 4f, 0f, false, false, -2.525f, 5.77f)
            }
            lucidePath(strokeWidth) {
                moveTo(6.293f, 6.294f)
                arcToRelative(3f, 3f, 0f, false, true, -.287f, -1.098f)
                lineToRelative(-.004f, -.07f)
                arcToRelative(3f, 3f, 0f, false, true, 5.968f, -.543f)
                curveToRelative(.05f, .02f, .057f, .01f, .059f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 5.968f, .542f)
                lineToRelative(-.004f, .071f)
                arcToRelative(3f, 3f, 0f, false, true, -.287f, 1.098f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9.228f, 10.852f)
                lineToRelative(-.923f, -.383f)
            }
            lucidePath(strokeWidth) {
                moveToRelative(9.228f, 13.148f)
                lineToRelative(-.923f, .383f)
            }
            lucidePath(strokeWidth) {
                moveTo(9.0f, 12.0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, 6.0f, 0f)
                arcToRelative(3.0f, 3.0f, 0f, true, false, -6.0f, 0f)
            }
}

public val LucideIcons.All.BrainCogDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.BrainCog: ImageVector
    @Composable get() = BrainCogDefinition.asImageVector()
