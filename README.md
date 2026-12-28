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
> **[v1.0.0](https://github.com/0ctobot/sync-dev-patches/releases/tag/v1.0.0)**&nbsp;&nbsp;•&nbsp;&nbsp;`main`&nbsp;&nbsp;•&nbsp;&nbsp;16 patches total
<details open>
<summary>📦 Sync for Reddit Dev&nbsp;&nbsp;•&nbsp;&nbsp;16 patches</summary>
<br>

**🎯 Supported versions:**

| v23.06.30-13:39 |
| :---: |

| 💊&nbsp;Patch | 📜&nbsp;Description | ⚙️&nbsp;Options |
|----------|----------------|-----------|
| [Disable Firebase Analytics](#disable-firebase-analytics) | Stops the app's analytics from starting, which also stops the launch crash when the app is hidden from Google Play services. |  |
| [Disable Sync for Lemmy sheet](#disable-sync-for-lemmy-sheet) | Stops the sheet at launch that announces the shutdown and asks you to sign up to Sync for Lemmy. |  |
| [Fix "Other Discussions"](#fix-other-discussions) | Fixes the "Other Discussions" feature. |  |
| [Fix "Restore Comment"](#fix-restore-comment) | Fixes the "Restore Comment" feature (requires Sync Ultra) by fetching from an alternative API. Also includes UI changes to make this feature more accessible. |  |
| [Fix Image Post Selftext](#fix-image-post-selftext) | Fixes selftext in image posts to properly render Markdown. |  |
| [Fix Reddit Video Links](#fix-reddit-video-links) | Fixes reddit video links (reddit.com/link/.../video) so they open in the native video player. |  |
| [Fix Reddit galleries](#fix-reddit-galleries) | Fixes Reddit image galleries failing to load ("Could not load gallery") since Reddit blocked /api/info for third-party clients. Galleries are loaded from /comments instead. |  |
| [Fix Redgifs API](#fix-redgifs-api) | Fixes "Error connecting to Redgifs": answers the Redgifs endpoints Sync relies on that were removed, uses Redgifs' temporary token, and fixes video ids taken from links like redgifs.com/watch/{id}/?92. Turn off Patcheddit's "Fix Redgifs API" when using this one: both change the same code. |  |
| [Fix imgur links](#fix-imgur-links) | Fixes imgur.com/a/ links to properly display in the image viewer. |  |
| [Fix inline images](#fix-inline-images) | Fixes images in text posts showing as plain links instead of rendering inline. Also adds captions below the images where applicable. |  |
| [Fix load more comments](#fix-load-more-comments) | Fixes "Error loading more comments" since Reddit blocked /api/morechildren for third-party clients. The missing comments are loaded from /comments instead. At the bottom of very large threads Reddit's 500 comment limit can still leave some out. |  |
| [Fix r/random](#fix-r-random) | Restores random subreddit functionality by fetching from an alternative API. |  |
| [Hide broken link previews](#hide-broken-link-previews) | Stops the empty preview cards under links in comments and posts, whose pictures came from Sync's own server that is now offline. Previews of YouTube videos still work and are kept. |  |
| [Predictive back gesture](#predictive-back-gesture) | Enables the predictive back gesture introduced in Android 13, except in the activities of Sync it breaks. |  |
| [Spoof client](#spoof-client) | Restores functionality of the app by using custom client ID (default included). | • OAuth client ID<br>• Redirect URI<br>• User agent |
| [Unlock Sync Ultra](#unlock-sync-ultra) | Unlocks Sync Ultra Lifetime. |  |

</details>

<!-- PATCHES_END -->

All patches are selected by default except **Disable Firebase Analytics**. The table above is
regenerated at each release; where each patch comes from is listed under [Credits](#credits).

### Hiding the app from Google Play services

If an app-hiding tool (Hide My Applist and similar) hides Sync from Google Play services, the app's
Firebase Analytics crashes it at launch with `Unknown calling package name`. Turn on
**Disable Firebase Analytics** when patching if you hide the app that way.

## How to use

In Morphe Manager, add this repository as a patch source by its address:

https://github.com/0ctobot/sync-dev-patches

or open https://morphe.software/add-source?github=0ctobot/sync-dev-patches on the phone. Then patch
your own copy of the Sync Dev APK. The bundle of each release, `patches-<version>.mpp`, can also be
downloaded from the releases page and added as a local patch file.

With the desktop CLI:

```
java -jar morphe-desktop-<version>-all.jar patch -p patches-<version>.mpp -o sync-dev-patched.apk sync-dev.apk
```

## Releases

A push to `main` runs `.github/workflows/release.yml`. When the new commits include a `feat:` or
`fix:` commit it builds the bundle, publishes a release with `patches-<version>.mpp`, and commits
`patches-bundle.json`, `patches-list.json`, `CHANGELOG.md` and the patches list above. Morphe Manager
reads `patches-bundle.json` on `main` to find the latest bundle, and shows `patches-bundle.png` as the
source's picture.

## Building

Needs JDK 21, the Android SDK (platform 36, build-tools 36) and a GitHub token with `read:packages`
for the Morphe Gradle plugin, as `gpr.user` / `gpr.key` in `~/.gradle/gradle.properties`.

```
./gradlew :patches:buildAndroid
```

The bundle is written to `patches/build/libs/patches-<version>.mpp`.

## Credits

This repository is an adaptation, for the Sync Dev build, of other people's work:

- **[humzakh/HK-Morphe-Patches](https://github.com/humzakh/HK-Morphe-Patches)** v1.10.0: Spoof client,
  Unlock Sync Ultra, Fix "Restore Comment", Fix "Other Discussions", Fix Image Post Selftext, Fix imgur
  links, Fix inline images, Fix r/random, Fix Reddit Video Links, Predictive back gesture, and the
  project layout. Changed here: obfuscated names and resource IDs rewritten for the Dev build; the
  Hacker News feed and the patches for other apps left out.
- **[trulow/sync-reddit-fixes](https://github.com/trulow/sync-reddit-fixes)** v1.2.0: Fix load more
  comments, Fix Reddit galleries, Fix Redgifs API, themselves ported from
  [notBrian2/revanced-rif-fixes](https://github.com/notBrian2/revanced-rif-fixes) and building on
  [wchill/patcheddit](https://github.com/wchill/patcheddit). Changed here: declared for the Dev build.
- **[wchill/patcheddit](https://github.com/wchill/patcheddit)**: the ideas for Disable Sync for Lemmy
  sheet and Hide broken link previews come from its patches of the same purpose. Both are written anew
  here, and the second keeps YouTube previews instead of removing all of them.

Disable Firebase Analytics is new. Adapted for Sync Dev by 0ctobot.

## License

Licensed under the [GNU General Public License v3.0](LICENSE), with the additional terms of the
original projects in [NOTICE](NOTICE).
