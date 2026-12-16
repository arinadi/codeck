# Codeck

Codeck is a personal fork of [DroidDeck](https://github.com/Droid-Deck/DroidDeck) aimed at a Linux developer
desktop on an Android phone: the Plasma desktop by touch on the phone and with a monitor through DeX, rootless, with
the tools installed by [mise](https://mise.jdx.dev).

It installs next to DroidDeck under its own name and app id (`io.github.arinadi.codeck`), so both can be on one phone.

## What works today

Codeck is DroidDeck with these changes:

- its own name and app id, set in [`codeck.properties`](../codeck.properties);
- the Android keyboard types into Konsole and other desktop apps (DroidDeck PR #3712, not yet merged there);
- when the Android keyboard opens in a Desktop session, the Linux display shrinks to the space above it instead of
  being covered.

Everything else, gaming included, is DroidDeck's own.

## Planned

- A Developer mode chosen at install: a lighter image for software development, native userland only.

## Get the APK

Download the newest `Codeck-*.apk` from [Releases](https://github.com/arinadi/codeck/releases). Each push to the `codeck` branch builds one.

The APK is signed with the public test key from DroidDeck's repository, not a private release key. Install only
APKs from this repository's Releases.

## Branches

| Branch | What |
|---|---|
| `codeck` | Codeck: DroidDeck plus the changes above (default) |
| `main` | An exact copy of DroidDeck's `main`, kept in sync |
| `fix/*`, `feat/*` | Changes meant for DroidDeck, cut from its `main` |

More in [CODECK.md](../CODECK.md).

## License and credit

GPL-3.0, like DroidDeck. Nearly all of the code is DroidDeck's, by its contributors. Problems with Codeck's own
changes belong here, not in DroidDeck's issues.
