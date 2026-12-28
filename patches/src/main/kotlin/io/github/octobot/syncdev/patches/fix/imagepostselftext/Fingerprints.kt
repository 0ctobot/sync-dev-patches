package io.github.octobot.syncdev.patches.fix.imagepostselftext

import app.morphe.patcher.Fingerprint


internal val CardSelftextPreviewTextViewExpandedBindFingerprint = Fingerprint(
    definingClass = "Lcom/laurencedawson/reddit_sync/ui/views/posts/cards/CardSelftextPreviewTextView;",
    name = "J",
    parameters = listOf("Lia/d;", "Z"),
    returnType = "V"
)

internal val SimpleSelftextPreviewTextViewExpandedBindFingerprint = Fingerprint(
    definingClass = "Lcom/laurencedawson/reddit_sync/ui/views/posts/simple/SimpleSelftextPreviewTextView;",
    name = "K",
    parameters = listOf("Lia/d;", "Z"),
    returnType = "V"
)
