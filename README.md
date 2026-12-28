# 0ctobot Sync Dev Patches

Patches for one app only: the **Dev build of Sync for Reddit**, final release.

| App | Package | Version |
| :-- | :-- | :-- |
| Sync for Reddit Dev | `com.laurencedawson.reddit_sync.dev` | `v23.06.30-13:39` (version code 23033) |

The regular and Pro builds of the same version are the same code under a different obfuscation
mapping. The class, method and resource names used here are the Dev build's, so these patches do not
fit the other two builds; use the original projects credited below for those.

Built for use with [Morphe](https://morphe.software) (patcher 2.3.0).

## Patches list

<!-- PATCHES_START -->
| Patch | What it does | Default | From |
| :-- | :-- | :-: | :-- |
| Spoof client | Restores functionality of the app by using a custom Reddit client ID. | on | HK |
| Unlock Sync Ultra | Unlocks Sync Ultra Lifetime. | on | HK |
| Fix "Restore Comment" | Fixes the "Restore Comment" feature (requires Sync Ultra) by fetching from an alternative API, with UI changes that make it easier to reach. | on | HK |
| Fix "Other Discussions" | Fixes the "Other Discussions" feature. | on | HK |
| Fix Image Post Selftext | Fixes selftext in image posts to properly render Markdown. | on | HK |
| Fix imgur links | Fixes imgur.com/a/ links to properly display in the image viewer. | on | HK |
| Fix inline images | Fixes images in text posts showing as plain links instead of rendering inline, and adds captions below them where applicable. | on | HK |
| Fix r/random | Restores random subreddit functionality by fetching from an alternative API. | on | HK |
| Fix Reddit Video Links | Fixes Reddit video links (reddit.com/link/.../video) so they open in the native video player. | on | HK |
| Predictive back gesture | Enables the Android 13 predictive back gesture, except in the activities of Sync it breaks. | on | HK |
| Fix load more comments | Fixes "Error loading more comments": the missing comments are loaded from /comments, since Reddit blocked /api/morechildren. | on | trulow |
| Fix Reddit galleries | Fixes "Could not load gallery": galleries are loaded from /comments, since Reddit blocked /api/info. | on | trulow |
| Fix Redgifs API | Fixes "Error connecting to Redgifs". | on | trulow |
| Disable Sync for Lemmy sheet | Stops the sheet at launch that announces the shutdown and asks you to sign up to Sync for Lemmy. | on | new |
| Hide broken link previews | Stops the empty website preview cards under links, whose pictures came from Sync's own server that is now offline. Previews of YouTube videos are kept. | on | new |
| Disable Firebase Analytics | Stops the app's analytics from starting. Needed if you hide the app from Google Play services (see below). | off | new |
<!-- PATCHES_END -->

### Hiding the app from Google Play services

If an app-hiding tool (Hide My Applist and similar) hides Sync from Google Play services, the app's
Firebase Analytics crashes it at launch with `Unknown calling package name`. Turn on
**Disable Firebase Analytics** when patching if you hide the app that way.

## How to use

Build the bundle (below) or take `patches-<version>.mpp` from a release, copy it to the phone and add
it in Morphe Manager as a local patch file. Then patch your own copy of the Sync Dev APK.

With the desktop CLI:

```
java -jar morphe-desktop-<version>-all.jar patch -p patches-<version>.mpp -o sync-dev-patched.apk sync-dev.apk
```

Morphe Manager shows a picture only for a source added by its repository address, not for a local
file. For such a source it uses `patches-bundle.png`, the file next to `patches-bundle.json`.

## Building

Needs JDK 21, the Android SDK (platform 36, build-tools 36) and a GitHub token with `read:packages`
for the Morphe Gradle plugin, as `gpr.user` / `gpr.key` in `~/.gradle/gradle.properties`.

```
./gradlew :patches:buildAndroid
```

The bundle is written to `patches/build/libs/patches-<version>.mpp`.

## Credits

This repository is an adaptation, for the Sync Dev build, of other people's work:

- **[humzakh/HK-Morphe-Patches](https://github.com/humzakh/HK-Morphe-Patches)** v1.10.0. The patches
  marked "HK" above and the project layout. Changed here: obfuscated names and resource IDs rewritten
  for the Dev build; the Hacker News feed and the patches for other apps left out.
- **[trulow/sync-reddit-fixes](https://github.com/trulow/sync-reddit-fixes)** v1.2.0. The patches
  marked "trulow" above, themselves ported from
  [notBrian2/revanced-rif-fixes](https://github.com/notBrian2/revanced-rif-fixes) and building on
  [wchill/patcheddit](https://github.com/wchill/patcheddit). Changed here: declared for the Dev build.
- **[wchill/patcheddit](https://github.com/wchill/patcheddit)**. The ideas for "Disable Sync for Lemmy
  sheet" and "Hide broken link previews" come from its patches of the same purpose; both are written
  anew here, and the second keeps YouTube previews instead of removing all of them.

Adapted for Sync Dev by 0ctobot.

## License

Licensed under the [GNU General Public License v3.0](LICENSE), with the additional terms of the
original projects in [NOTICE](NOTICE).
