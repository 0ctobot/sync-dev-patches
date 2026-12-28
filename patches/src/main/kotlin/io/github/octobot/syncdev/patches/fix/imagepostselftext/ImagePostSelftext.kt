package io.github.octobot.syncdev.patches.fix.imagepostselftext

import io.github.octobot.syncdev.patches.SyncForRedditCompatible

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

private const val EXTENSION_CLASS_DESCRIPTOR = "Lio/github/octobot/syncdev/extension/ImagePostSelftextExtension;"

val imagePostSelftextPatch = bytecodePatch(
    name = "Fix Image Post Selftext",
    description = "Fixes selftext in image posts to properly render Markdown.",
    default = true,
) {
    extendWith("extensions/syncdev.mpe")
    compatibleWith(*SyncForRedditCompatible)

    execute {
        listOf(
            CardSelftextPreviewTextViewExpandedBindFingerprint,
            SimpleSelftextPreviewTextViewExpandedBindFingerprint
        ).forEach { fingerprint ->
            fingerprint.method.apply {
                val instructions = this.implementation?.instructions?.toList() ?: emptyList()
                val cIndex = instructions.indexOfFirst { instr ->
                    (instr as? ReferenceInstruction)?.reference?.let { ref ->
                        ref is MethodReference && ref.name == "c" && ref.definingClass == "Lyb/a;"
                    } == true
                }
                if (cIndex != -1) {
                    replaceInstruction(cIndex, "invoke-static {p0, p1}, $EXTENSION_CLASS_DESCRIPTOR->getOptions(Landroid/widget/TextView;Lia/d;)Lyb/a;")
                }
            }
        }
    }
}
