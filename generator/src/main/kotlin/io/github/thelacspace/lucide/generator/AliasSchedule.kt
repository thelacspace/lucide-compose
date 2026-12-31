package io.github.thelacspace.lucide.generator

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.File
import java.time.LocalDate

/** How long an old name compiles with a warning. */
private const val WARNING_MONTHS = 6L

/** How long it then stays as a compile error that still offers the new name, before removal. */
private const val ERROR_MONTHS = 3L

data class OldName(
    val oldName: String,
    val newName: String,
    val level: String,
    val errorFrom: LocalDate,
    val removeFrom: LocalDate
)

private data class Rename(val newName: String, val since: LocalDate)

/**
 * Tracks every renamed icon in a committed file, so the removal date of an old name is ours:
 * it does not move, even if Lucide drops the alias from its metadata earlier.
 */
class AliasSchedule(private val file: File, private val today: LocalDate) {

    /**
     * Records the [upstream] renames (old name to new name) and returns the old names that
     * should still be generated, given the current [icons].
     */
    fun update(upstream: Map<String, String>, icons: Set<String>): List<OldName> {
        val renames = read()
        upstream.forEach { (old, new) -> renames[old] = Rename(new, renames[old]?.since ?: today) }
        // A name that is an icon again is no longer an old name.
        renames.keys.removeAll(icons)
        write(renames)

        return renames.mapNotNull { (old, rename) ->
            val errorFrom = rename.since.plusMonths(WARNING_MONTHS)
            val removeFrom = errorFrom.plusMonths(ERROR_MONTHS)
            // Entries stay in the file after removal, so an expired name is never brought back.
            if (today >= removeFrom) return@mapNotNull null

            // Follow chains such as A -> B -> C. Deleted icons have nothing to point to.
            var target = rename.newName
            val seen = mutableSetOf(old)
            while (target !in icons) {
                if (!seen.add(target)) return@mapNotNull null
                target = renames[target]?.newName ?: return@mapNotNull null
            }

            val level = if (today < errorFrom) "WARNING" else "ERROR"
            OldName(old, target, level, errorFrom, removeFrom)
        }
    }

    private fun read(): java.util.SortedMap<String, Rename> {
        val renames = sortedMapOf<String, Rename>()
        if (!file.exists()) return renames

        Json.parseToJsonElement(file.readText()).jsonObject.forEach { (old, value) ->
            val entry = value.jsonObject
            renames[old] = Rename(
                entry.getValue("newName").jsonPrimitive.content,
                LocalDate.parse(entry.getValue("since").jsonPrimitive.content)
            )
        }
        return renames
    }

    // One line per name keeps pull request diffs readable.
    private fun write(renames: Map<String, Rename>) {
        val lines = renames.entries.joinToString(",\n") { (old, rename) ->
            """  "$old": {"newName": "${rename.newName}", "since": "${rename.since}"}"""
        }
        file.writeText("{\n$lines\n}\n")
    }
}
