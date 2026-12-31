# Contributing

## Setup

You need JDK 17 and the Android SDK.

## Generating the icons

The sources under `src/commonMain` are generated and committed. To generate them from a local
[Lucide](https://github.com/lucide-icons/lucide) checkout:

```bash
git clone https://github.com/lucide-icons/lucide.git ../lucide
./gradlew generateLucide -PlucideIconsDir=../lucide/icons
```

You can also set `lucideIconsDir=../lucide/icons` in `local.properties`. Set the `lucide` version in
`gradle/libs.versions.toml` to match the checkout.

## Tests

```bash
./gradlew :generator:test                              # the generator
./gradlew jvmTest -PlucideIconsDir=../lucide/icons     # compares every icon with its SVG
```

## Automatic updates

The [Update Lucide icons](https://github.com/thelacspace/lucide-compose/actions/workflows/update-lucide.yml) workflow
checks for a new Lucide release every day. It can also be started with **Run workflow** (leave the version empty
for the latest one). It opens a pull request: click **Approve workflows to run** on it, then merge once the checks pass.

The workflow fails, and leaves `main` untouched, when Lucide's files contain something the generator does not know,
or when a generated icon does not look like its SVG.

## Renamed icons

The retention periods for old names are set in
[`AliasSchedule.kt`](generator/src/main/kotlin/io/github/thelacspace/lucide/generator/AliasSchedule.kt),
and the dates are kept in [`generator/aliases.json`](generator/aliases.json).

## Releasing

Merging a pull request into `main` publishes to Maven Central when `v<version>` has no GitHub release yet.
A released version cannot be changed or removed. To release a fix for the same Lucide version,
set `libraryPostfix` in `build.gradle.kts` (for example `-1`). The next Lucide update clears it.

Publishing also tells [klibs.io](https://klibs.io) about the new version.

## Repository settings

For maintainers of the repository:

- **Actions → General → Allow GitHub Actions to create and approve pull requests**, for the update workflow.
- Secrets for publishing: `MAVEN_CENTRAL_USERNAME` and `MAVEN_CENTRAL_PASSWORD` (a Central Portal
  [user token](https://central.sonatype.com/usertoken), which can expire), `SIGNING_KEY_ID`, `SIGNING_PASSWORD`
  and `GPG_KEY_CONTENTS`.
