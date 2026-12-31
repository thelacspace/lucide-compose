package io.github.thelacspace.lucide.all

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.LucideIconDefinition
import io.github.thelacspace.lucide.asImageVector
import io.github.thelacspace.lucide.lucidePath

private val _ActivityDefinition = LucideIconDefinition("TableTennis") { strokeWidth ->
    lucidePath(strokeWidth) {
                moveTo(20.925f, 15.271f)
                arcTo(9f, 9f, 0f, false, false, 6.636f, 4.636f)
                lineTo(4.775f, 6.497f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.486f)
                lineToRelative(.267f, .267f)
                arcToRelative(.5f, .5f, 0f, false, true, 0f, .707f)
                lineToRelative(-2.416f, 2.416f)
                arcToRelative(1f, 1f, 0f, true, false, 3.001f, 3f)
                lineToRelative(2.42f, -2.422f)
                arcToRelative(.5f, .5f, 0f, false, true, .708f, 0f)
                lineToRelative(.267f, .267f)
                arcToRelative(6f, 6f, 0f, false, false, 6.03f, 1.487f)
            }
            lucidePath(strokeWidth) {
                moveTo(3.79f, 7.79f)
                lineTo(14f, 18f)
            }
            lucidePath(strokeWidth) {
                moveTo(14.0f, 18.0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, 8.0f, 0f)
                arcToRelative(4.0f, 4.0f, 0f, true, false, -8.0f, 0f)
            }
}

public val LucideIcons.All.TableTennisDefinition: LucideIconDefinition
    get() = _ActivityDefinition

public val LucideIcons.All.TableTennis: ImageVector
    @Composable get() = TableTennisDefinition.asImageVector()
