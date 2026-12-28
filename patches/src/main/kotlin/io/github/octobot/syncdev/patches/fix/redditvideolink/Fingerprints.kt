package io.github.octobot.syncdev.patches.fix.redditvideolink

import app.morphe.patcher.Fingerprint

internal val linkHandlerOpenLinkFingerprint = Fingerprint(
    strings = listOf("Opening strange reddit video link", "Opening link: ")
)


