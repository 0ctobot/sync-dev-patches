package io.github.octobot.syncdev.patches.misc

import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.extensions.InstructionExtensions.removeInstruction
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.classDefBy
import io.github.octobot.syncdev.patches.SyncForRedditCompatible
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.TypeReference

/** The source file of the sheet announcing the shutdown and advertising Sync for Lemmy. */
private const val SHEET_SOURCE = "ClosingBottomSheetFragment.java"

private val SHOW_SHEET_PARAMETERS = listOf("Ljava/lang/Class;", "Landroidx/fragment/app/FragmentManager;")

internal val mainActivityOnCreateFingerprint = Fingerprint(
    definingClass = "Lcom/laurencedawson/reddit_sync/ui/activities/MainActivity;",
    name = "onCreate",
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;"),
)

/**
 * Stops the "Sync for Reddit is shutting down, join us on Lemmy" sheet from opening at launch.
 *
 * The main activity ends its start-up by naming the sheet's class and handing it to the helper that
 * shows a sheet. Only that last call is taken out. It is found by what it is handed rather than by
 * its position, and the class it is handed is checked to be the sheet.
 */
@Suppress("unused")
val disableLemmySheetPatch = bytecodePatch(
    name = "Disable Sync for Lemmy sheet",
    description = "Stops the sheet at launch that announces the shutdown and asks you to sign up to Sync for Lemmy.",
    default = true
) {
    compatibleWith(*SyncForRedditCompatible)

    execute {
        mainActivityOnCreateFingerprint.method.apply {
            val sheetClassIndex = instructions.indexOfLast { instruction ->
                instruction.opcode == Opcode.CONST_CLASS &&
                    ((instruction as ReferenceInstruction).reference as? TypeReference)
                        ?.let { classDefBy(it.type).sourceFile == SHEET_SOURCE } == true
            }
            check(sheetClassIndex >= 0) { "The main activity does not name the Sync for Lemmy sheet" }

            val showIndex = (sheetClassIndex + 1..instructions.lastIndex).firstOrNull { index ->
                val instruction = instructions[index]
                instruction.opcode == Opcode.INVOKE_STATIC &&
                    ((instruction as ReferenceInstruction).reference as MethodReference).let {
                        it.returnType == "V" && it.parameterTypes.map(CharSequence::toString) == SHOW_SHEET_PARAMETERS
                    }
            } ?: error("The call showing the Sync for Lemmy sheet was not found")

            removeInstruction(showIndex)
        }
    }
}
