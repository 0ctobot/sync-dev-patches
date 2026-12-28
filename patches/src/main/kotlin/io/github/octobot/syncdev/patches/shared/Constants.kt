package io.github.octobot.syncdev.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    /** Sync's final release. */
    private const val SYNC_VERSION = "v23.06.30-13:39"

    /** The Dev build, which is the only one this repository's patches are for. */
    val COMPATIBILITY_SYNC_DEV = Compatibility(
        name = "Sync for Reddit Dev",
        packageName = "com.laurencedawson.reddit_sync.dev",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x313235,
        targets = listOf(AppTarget(version = SYNC_VERSION)),
    )

    val COMPATIBILITY_SYNC_ALL = arrayOf(COMPATIBILITY_SYNC_DEV)

    const val EXTENSION = "extensions/syncdev.mpe"
    const val EXTENSION_PACKAGE = "Lio/github/octobot/syncdev/extension"

    const val NETWORK_RESPONSE = "Lcom/android/volley/NetworkResponse;"
    const val VOLLEY_RESPONSE = "Lcom/android/volley/Response;"
    const val VOLLEY_REQUEST = "Lcom/android/volley/Request;"
}
