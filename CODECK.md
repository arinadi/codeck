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

Codeck builds on GitHub Actions with DroidDeck's own workflows. On the `codeck` branch start them by hand:

```bash
gh workflow run build.yml --ref codeck
gh workflow run unit-tests.yml --ref codeck
```
