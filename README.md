# Lucide Compose

[![Publish to Maven Central](https://github.com/thelacspace/lucide-compose/actions/workflows/publish.yml/badge.svg)](https://github.com/thelacspace/lucide-compose/actions/workflows/publish.yml)

A Kotlin Multiplatform library providing [Lucide Icons](https://lucide.dev/) (v1.98.0) as `ImageVector`s for Jetpack Compose and Compose Multiplatform.

## Features

- **Up-to-date**: Includes icons from **Lucide v1.98.0**.
- **Multiplatform support**: Works on Android, iOS, JVM (Desktop), and Web (Wasm).
- **Fully Customizable**: Adjust stroke width, color, and size globally or per icon.
- **Categorized**: Icons are organized into categories for easier discovery.
- **Type-safe**: Use icons directly as `ImageVector` objects.

## Installation

### For Compose Multiplatform (Common)

Add the following to your `commonMain` dependencies in `build.gradle.kts`:

```kotlin
sourceSets {
    commonMain.dependencies {
        implementation("io.github.thelacspace:lucide-compose:1.98.0")
    }
}
```

### For Jetpack Compose (Android only)

Add the dependency to your app's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("io.github.thelacspace:lucide-compose:1.98.0")
}
```

*(Note: The version follows the format `[lucide-version]-[library-patch]`, e.g., `1.98.0`)*

## Usage

### Basic Usage

Use icons directly from the `LucideIcons` object. Each icon is available as a `@Composable` property that automatically resolves its configuration.

```kotlin
import androidx.compose.material3.Icon
import dev.lucide.LucideIcons
import dev.lucide.categories.Animals

@Composable
fun MyScreen() {
    Icon(
        imageVector = LucideIcons.Animals.Cat,
        contentDescription = "Cat Icon"
    )
}
```

### Global Customization

You can customize the appearance of all icons in a sub-tree using `LocalLucideIconConfig`:

```kotlin
import dev.lucide.LocalLucideIconConfig
import dev.lucide.LucideIconConfig

CompositionLocalProvider(
    LocalLucideIconConfig provides LucideIconConfig(
        strokeWidth = 1.5f,
        color = Color.Blue,
        size = 32.dp
    )
) {
    // Icons inside this provider will use the custom configuration
    Icon(imageVector = LucideIcons.Animals.Dog, contentDescription = "Dog")
}
```

### Individual Customization

If you need a specific icon with unique settings, you can use its `Definition` and convert it manually:

```kotlin
import dev.lucide.asImageVector

val customIcon = LucideIcons.Animals.BirdDefinition.asImageVector(
    size = 48.dp,
    strokeWidth = 3f
)

Icon(imageVector = customIcon, contentDescription = "Custom Bird")
```

## Renamed Icons

When Lucide renames an icon, the old name stays for 9 months as a `@Deprecated` alias, so your IDE can replace it.

| Time since the rename was first released | Old name |
| --- | --- |
| 0 to 6 months | Compiles with a deprecation warning |
| 6 to 9 months | Compile error, with the IDE quick fix still available |
| After 9 months | Removed |

Each step takes effect with the first release on or after its date, which is written in the deprecation message.
The dates come from [`generator/aliases.json`](generator/aliases.json), and the periods are set in
[`AliasSchedule.kt`](generator/src/main/kotlin/io/github/thelacspace/lucide/generator/AliasSchedule.kt).

## Categories

Icons are grouped into various categories including:

- **Accessibility**: `LucideIcons.Accessibility`
- **Animals**: `LucideIcons.Animals`
- **Arrows**: `LucideIcons.Arrows`
- **Buildings**: `LucideIcons.Buildings`
- **Communication**: `LucideIcons.Communication`
- **Devices**: `LucideIcons.Devices`
- **Finance**: `LucideIcons.Finance`
- **Navigation**: `LucideIcons.Navigation`
- **Weather**: `LucideIcons.Weather`
- ...and many more.

## Why Lucide Compose?

- **Type-safe**: Avoid string-based resource lookups.
- **Dynamic**: Change stroke width and size at runtime without extra XML assets.
- **Native**: Built using `ImageVector`, ensuring smooth integration with Compose's rendering engine.

## Development

### Generating Icons

The icons are generated from SVG files and metadata provided by the [Lucide project](https://github.com/lucide-icons/lucide).
The generated sources are committed to this repository.

#### Automatic updates

The [Update Lucide icons](https://github.com/thelacspace/lucide-compose/actions/workflows/update-lucide.yml) workflow checks for a new Lucide release every day.
To update right away, open it and click **Run workflow** (leave the version empty for the latest one).
It opens a pull request. Click **Approve workflows to run** on the PR, then merge it once the checks pass.

The workflow fails, and leaves `main` untouched, when Lucide's files contain something the generator does not know,
or when a generated icon does not look like its SVG. To run that comparison yourself:

```bash
./gradlew jvmTest -PlucideIconsDir=../lucide/icons
```

The repository setting **Allow GitHub Actions to create and approve pull requests** must be enabled.

#### Running locally

1.  **Clone the Lucide repository**:
    ```bash
    git clone https://github.com/lucide-icons/lucide.git ../lucide
    ```
2.  **Configure the source directory**:
    Add `lucideIconsDir` to your `local.properties` pointing to the cloned repository:
    ```properties
    lucideIconsDir=../lucide/icons
    ```
    Alternatively, you can pass it via command line:
    ```bash
    ./gradlew generateLucide -PlucideIconsDir=../lucide/icons
    ```
3.  **Run Generation**:
    ```bash
    ./gradlew generateLucide
    ```

## Publishing

Merging a pull request into `main` publishes a new version when `v<version>` has no GitHub release yet.
The workflow uploads to Maven Central and releases it right away. A released version cannot be changed or removed.

To release a fix for the same Lucide version, set `libraryPostfix` in `build.gradle.kts` (for example `-1`).

## License

This library is based on [Lucide Icons](https://lucide.dev/), which is licensed under the [ISC License](https://github.com/lucide-icons/lucide/blob/main/LICENSE).
