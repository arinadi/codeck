# Codeck

Codeck is a personal fork of [DroidDeck](https://github.com/Droid-Deck/DroidDeck) aimed at software development: the
same rootless Linux runtime, with a Developer mode chosen at install (planned) next to DroidDeck's Gaming mode.
It installs beside the official DroidDeck under its own app id.

## Branches

- `main` mirrors `Droid-Deck/DroidDeck` `main` and is never edited.
- `codeck` is `main` plus the changes below; Codeck's APK is built from it.
- A change meant for DroidDeck is made on its own branch from `upstream/main`, sent there as a pull request, then
  merged into `codeck`.

## Name and app id

`codeck.properties` at the repository root holds the app id and the launcher name:

```properties
codeck.applicationId=io.github.arinadi.codeck
codeck.appName=Codeck
```

`codeck.gradle` reads it and sets the app id, and overrides the `app_name` string in every language that DroidDeck
translates, so the launcher shows the same name in every locale. Renaming Codeck is a change to this one file.
Without `codeck.properties` the build is DroidDeck's own.

The Kotlin package `com.droiddeck.launcher` is not renamed: Android only needs a unique app id to install two copies.

## Building

Codeck builds on GitHub Actions with DroidDeck's own workflows. `codeck` is the default branch of the fork, and
`.github/workflows/codeck-release.yml` does two things:

- a push to `codeck` starts Build APK on it (DroidDeck's `build.yml` only builds `main` by itself);
- when that build succeeds, its APK is published as a GitHub Release, `Codeck-<versionName>-<commit>.apk`, and only the
  newest five Codeck releases are kept.

Its release step depends on `codeck` staying the default branch: GitHub reads `workflow_run` triggers from the default
branch only. The APK is signed with DroidDeck's public test key (`keystore/testkey.p12`).

Unit tests are still started by hand:

```bash
gh workflow run unit-tests.yml --ref codeck
```
