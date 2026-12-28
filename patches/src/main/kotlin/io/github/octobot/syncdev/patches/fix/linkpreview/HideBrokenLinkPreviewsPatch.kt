package io.github.octobot.syncdev.patches.fix.linkpreview

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructionsWithLabels
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.classDefBy
import app.morphe.patcher.util.smali.ExternalLabel
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import io.github.octobot.syncdev.patches.SyncForRedditCompatible

private const val PREVIEW_HELPER_SOURCE = "WebsitePreviewHelper.java"
private const val LINK_TYPE_HELPER_SOURCE = "LinkTypeHelper.java"

/**
 * Decides from a link's address alone whether a website preview is drawn for it. Found by one of
 * the sites it lists as never previewed.
 */
internal val websitePreviewAllowedFingerprint = Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
    strings = listOf("repostsleuth.com"),
    custom = { _, classDef -> classDef.sourceFile == PREVIEW_HELPER_SOURCE },
)

/**
 * Builds the address a preview's picture is loaded from: YouTube's own thumbnail for a YouTube
 * video, and Sync's server for everything else.
 */
internal val websitePreviewImageUrlFingerprint = Fingerprint(
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    returnType = "Ljava/lang/String;",
    parameters = listOf("Ljava/lang/String;"),
    strings = listOf("https://ap.syncforreddit.com/image?url=", "https://i.ytimg.com/vi/"),
    custom = { _, classDef -> classDef.sourceFile == PREVIEW_HELPER_SOURCE },
)

/**
 * Website previews (a Sync Ultra feature) draw a card with a picture under links in comments and
 * posts. The picture comes from Sync's own server, which no longer answers, so every card is a
 * large empty box with a broken-image icon. The one exception is a YouTube video, whose thumbnail
 * the app takes from YouTube itself.
 *
 * This keeps the cards for YouTube videos and stops the app from drawing one for any other link,
 * which then shows as the ordinary link it is.
 */
@Suppress("unused")
val hideBrokenLinkPreviewsPatch = bytecodePatch(
    name = "Hide broken link previews",
    description = "Stops the empty preview cards under links in comments and posts, whose pictures came from " +
        "Sync's own server that is now offline. Previews of YouTube videos still work and are kept.",
    default = true
) {
    compatibleWith(*SyncForRedditCompatible)

    execute {
        // The app's own test for "this link is a YouTube video" is the first thing the method building
        // the picture's address asks, before it answers with YouTube's thumbnail.
        val isYouTubeVideo = websitePreviewImageUrlFingerprint.method.instructions
            .first { it.opcode == Opcode.INVOKE_STATIC }
            .let { (it as ReferenceInstruction).reference as MethodReference }
        check(
            isYouTubeVideo.returnType == "Z" &&
                isYouTubeVideo.parameterTypes.map(CharSequence::toString) == listOf("Ljava/lang/String;") &&
                classDefBy(isYouTubeVideo.definingClass).sourceFile == LINK_TYPE_HELPER_SOURCE
        ) { "Unexpected YouTube test in the website preview helper: $isYouTubeVideo" }

        websitePreviewAllowedFingerprint.method.apply {
            addInstructionsWithLabels(
                0,
                """
                    invoke-static { p0 }, $isYouTubeVideo
                    move-result v0
                    if-nez v0, :previewable
                    const/4 v0, 0x0
                    return v0
                """,
                ExternalLabel("previewable", getInstruction(0))
            )
        }
    }
}
