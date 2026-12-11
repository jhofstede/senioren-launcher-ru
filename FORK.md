# Our fork (jhofstede)

This fork of [yhurynovich/senioren-launcher-ru](https://github.com/yhurynovich/senioren-launcher-ru) runs on one phone: my mother's. It contains changes that are offered upstream as pull requests but are not merged yet.

## What differs from upstream

- Our own features, each on a `feature/*` branch and merged into `main`.
- **Updates come from this fork.** `GitHubService.REPO` points here, so the launcher installs our releases, not upstream's (those are signed with another key and would be refused).
- **Our own signing key.** The debug build (the one we release, like upstream does) is signed with our key when `keystore.properties` exists.
- **CI only builds and tests.** It no longer publishes releases: an APK built on GitHub is signed with another key.
- **Version numbers:** `versionName` is `<upstream version>-jh.<build>` and `versionCode` is `<upstream versionCode> * 100 + <build>`, so every release of ours is newer than the one before, also after taking in a new upstream version.

## Signing key

The key lives outside the repo, in `~/Documents/development-private/senioren-launcher-signing/`:

- `release.jks`: the key itself
- `keystore.properties`: its password; copy it to the repo root before building

**Keep both in a password manager.** Without this key no update installs on the phone any more: the launcher has to be removed and set up again, losing its settings.

## Releasing a new version

1. Raise the build number in `app/build.gradle.kts` (`versionCode` + 1, `-jh.<build>` + 1).
2. Build and test: `./gradlew assembleDebug testDebugUnitTest` (JDK 17).
3. Publish it as a normal release, **not** a pre-release (the launcher asks GitHub for the latest release, which skips pre-releases):

   ```
   GH_CONFIG_DIR=~/.config/gh-private gh release create v1.5.0-jh.2 \
     app/build/outputs/apk/debug/app-debug.apk \
     -R jhofstede/senioren-launcher-ru --title "1.5.0-jh.2" --notes "..."
   ```

The phone picks it up within a day, or straight away with Settings > Check for updates.

## Taking in upstream changes

```
git fetch upstream
git merge upstream/main
```

Keep our `REPO`, signing and version lines when they conflict, set the new upstream version with `-jh.1`, then release as above.
