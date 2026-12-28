package io.github.octobot.syncdev.patches

import io.github.octobot.syncdev.patches.shared.Constants

/**
 * The only app these patches are for: the Dev build of Sync's last release.
 *
 * The obfuscated class, method and resource names the patches use are this build's. The regular and
 * Pro builds of the same version are obfuscated differently, so the patches do not fit them.
 */
internal val SyncForRedditCompatible = arrayOf(Constants.COMPATIBILITY_SYNC_DEV)
