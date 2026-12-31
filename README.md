# Lucide Compose

[![Maven Central](https://img.shields.io/maven-central/v/io.github.thelacspace/lucide-compose)](https://central.sonatype.com/artifact/io.github.thelacspace/lucide-compose)
[![Publish](https://github.com/thelacspace/lucide-compose/actions/workflows/publish.yml/badge.svg)](https://github.com/thelacspace/lucide-compose/actions/workflows/publish.yml)
[![License](https://img.shields.io/github/license/thelacspace/lucide-compose)](LICENSE)

[Lucide](https://lucide.dev/) icons as `ImageVector`s for Jetpack Compose and Compose Multiplatform.

- Android, desktop, iOS and web from one dependency
- Stroke width and size can be changed at runtime
- Icons grouped by category, with names and tags you can search
- Updated automatically from Lucide releases

## Installation

The library is on Maven Central. Replace `<version>` with the latest one, shown in the Maven Central badge above:

```kotlin
repositories {
    mavenCentral()
}
```

Compose Multiplatform:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("io.github.thelacspace:lucide-compose:<version>")
        }
    }
}
```

Android only:

```kotlin
dependencies {
    implementation("io.github.thelacspace:lucide-compose:<version>")
}
```

Version catalog (`gradle/libs.versions.toml`):

```toml
[libraries]
lucide-compose = "io.github.thelacspace:lucide-compose:<version>"
```

## Supported platforms

| Platform | Targets | Minimum |
| --- | --- | --- |
| Android | `android` | API 24 |
| Desktop | `jvm` | Java 11 |
| iOS | `iosArm64`, `iosSimulatorArm64`, `iosX64` | |
| Web | `wasmJs` (browser) | |

Built with Kotlin 2.3 and Compose Multiplatform 1.10.

## Quick start

```kotlin
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import io.github.thelacspace.lucide.LucideIcons
import io.github.thelacspace.lucide.all.House

@Composable
fun HomeIcon() {
    Icon(imageVector = LucideIcons.All.House, contentDescription = "Home")
}
```

The examples use `Icon` from Material 3, which this library does not depend on.

## Usage

### All icons or by category

Every icon is in `LucideIcons.All`. Each one needs its own import from `io.github.thelacspace.lucide.all`.

Icons are also grouped by category, which only needs the `LucideIcons` import:

```kotlin
Icon(imageVector = LucideIcons.Animals.Cat, contentDescription = "Cat")
```

Prefer `LucideIcons.All` in code you want to keep stable: Lucide sometimes moves icons between categories.

### Color

Use the `tint` of `Icon`:

```kotlin
Icon(imageVector = LucideIcons.Animals.Dog, contentDescription = "Dog", tint = Color.Blue)
```

To color every icon below a point in your UI, set it in the config:

```kotlin
CompositionLocalProvider(LocalLucideIconConfig provides LucideIconConfig(color = Color.Red)) {
    Image(imageVector = LucideIcons.Animals.Dog, contentDescription = "Dog")
}
```

A tint given where the icon is drawn wins, so with `Icon` this color only shows with `tint = Color.Unspecified`.

### Size and stroke width

Set defaults for everything below a point in your UI:

```kotlin
CompositionLocalProvider(
    LocalLucideIconConfig provides LucideIconConfig(strokeWidth = 1.5f, size = 32.dp)
) {
    Icon(imageVector = LucideIcons.Animals.Dog, contentDescription = "Dog")
}
```

Or for a single icon, through its definition:

```kotlin
import io.github.thelacspace.lucide.all.BirdDefinition
import io.github.thelacspace.lucide.asImageVector

val bird = LucideIcons.All.BirdDefinition.asImageVector(size = 48.dp, strokeWidth = 3f)
```

With `absoluteStrokeWidth = true`, lines keep the same thickness at any size.

### Search by name or tag

```kotlin
import io.github.thelacspace.lucide.LucideMetadata

val results = LucideMetadata.allIcons.filter { icon ->
    icon.name.contains(query, ignoreCase = true) || query in icon.tags
}
// In a composable: Icon(imageVector = results.first().vector, contentDescription = null)
```

## Versions

The version is the Lucide version, followed by `-1`, `-2` and so on when the library itself is fixed. See the [releases](https://github.com/thelacspace/lucide-compose/releases) for what changed.

## Renamed icons

When Lucide renames an icon, the old name stays for 9 months as a `@Deprecated` alias, so your IDE can replace it.

| Time since the rename was first released | Old name |
| --- | --- |
| 0 to 6 months | Compiles with a deprecation warning |
| 6 to 9 months | Compile error, with the IDE quick fix still available |
| After 9 months | Removed |

Each step takes effect with the first release on or after its date, which is written in the deprecation message.

## Development

You need JDK 17 and the Android SDK.

The sources under `src/commonMain` are generated and committed. To generate them from a local
[Lucide](https://github.com/lucide-icons/lucide) checkout:

```bash
git clone https://github.com/lucide-icons/lucide.git ../lucide
./gradlew generateLucide -PlucideIconsDir=../lucide/icons
```

You can also set `lucideIconsDir=../lucide/icons` in `local.properties`. Set the `lucide` version in
`gradle/libs.versions.toml` to match the checkout.

Tests:

```bash
./gradlew :generator:test                              # the generator
./gradlew jvmTest -PlucideIconsDir=../lucide/icons     # compares every icon with its SVG
```

### Automatic updates

The [Update Lucide icons](https://github.com/thelacspace/lucide-compose/actions/workflows/update-lucide.yml) workflow
checks for a new Lucide release every day. It can also be started with **Run workflow** (leave the version empty
for the latest one). It opens a pull request: click **Approve workflows to run** on it, then merge once the checks pass.

The workflow fails, and leaves `main` untouched, when Lucide's files contain something the generator does not know,
or when a generated icon does not look like its SVG.

It needs the repository setting **Allow GitHub Actions to create and approve pull requests**.

The retention periods for old names are set in
[`AliasSchedule.kt`](generator/src/main/kotlin/io/github/thelacspace/lucide/generator/AliasSchedule.kt),
and the dates are kept in [`generator/aliases.json`](generator/aliases.json).

### Releasing

Merging a pull request into `main` publishes to Maven Central when `v<version>` has no GitHub release yet.
A released version cannot be changed or removed. To release a fix for the same Lucide version,
set `libraryPostfix` in `build.gradle.kts` (for example `-1`).

Publishing also tells [klibs.io](https://klibs.io) about the new version.

## License

The library is licensed under the [Apache License 2.0](LICENSE).

The icons come from [Lucide](https://lucide.dev/) and are licensed under the ISC License. Some of them are derived
from [Feather](https://feathericons.com/) and are under the MIT License. Both notices are in
[LICENSE-LUCIDE](LICENSE-LUCIDE).
