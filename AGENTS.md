# AGENTS.md - Developer & Agent Guidelines

## Project Overview & Tech Stack

This repository contains various Java code examples in order to experiment with new APIs and code changes.

- **Language & Runtime:** Java 25 (`JavaLanguageVersion.of(25)`), compiled with `--release 25` and `--enable-preview`.
- **Build System:** Single-module Gradle project (root `build.gradle`/`settings.gradle`, no subprojects).
- **Frameworks & DI:** Jakarta EE / CDI injection.
- **Dependency updates:** Managed automatically by Renovate (`renovate.json`); avoid manually bumping versions it already handles.
- **Further reading:** `Jenkinsfile*` (CI pipelines, which run build + `spotlessCheck` + tests).

## How to build & test

- Build: `./gradlew build`
- Run all tests: `./gradlew test`
- Run smoke tests only: `./gradlew testSmoke`
- Run special tests only: `./gradlew testSpecial`
- Apply formatting: `./gradlew spotlessApply`
- Check formatting: `./gradlew spotlessCheck`
- Note: `--enable-preview` is required for compiling/running code outside Gradle (e.g. via `javac`/`java` directly).
- Note: `openApiGenerate` runs before `compileJava`; generated sources live under `build/generate-resources/main/src/gen/java` and are excluded from Spotless.
- Note: Spotless is configured with `ratchetFrom('origin/master')`, so `spotlessApply`/`spotlessCheck` only consider files changed since `origin/master`, not the whole repository.

## Testing guidelines

- New and migrated tests must be written using JUnit 6 (Jupiter). A `junit-vintage-engine` is kept for existing legacy JUnit 4 tests.
- Assertions should be done using `AssertJ`
- Preferred Mock Framework is `Mockito`
  - `Mockito` test classes should be annotated using `@MockitoSettings` in order to have mocks be injected using the `@Mock` annotation.
  - The use of `Strictness.LENIENT` is not allowed and proper per test method verification is required.
  - A `verifyMocks()` method using `verifyNoMoreInteractions()` for all created mocks for no more invocations must exist if `Mockito` is used
- Before any commit the format guidelines covered by the `gradlew spotlessApply` task should be applied
- Fields within test classes should use the default scope and do not need to be private
