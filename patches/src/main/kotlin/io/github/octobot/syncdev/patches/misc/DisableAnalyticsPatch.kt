package io.github.octobot.syncdev.patches.misc

import app.morphe.patcher.patch.resourcePatch
import io.github.octobot.syncdev.patches.SyncForRedditCompatible
import org.w3c.dom.Element

/** The manifest switch Firebase Analytics reads before it starts anything. */
private const val DEACTIVATED = "firebase_analytics_collection_deactivated"

/**
 * Switches Firebase Analytics off for good.
 *
 * At launch the analytics library connects to Google Play services, and it does not catch the
 * refusal Play services answers with when it cannot see the app (hidden from it by an app-hiding
 * tool, for instance): the app crashes with "Unknown calling package name". With collection
 * deactivated in the manifest the library never connects.
 */
@Suppress("unused")
val disableAnalyticsPatch = resourcePatch(
    name = "Disable Firebase Analytics",
    description = "Stops the app's analytics from starting, which also stops the launch crash " +
        "when the app is hidden from Google Play services.",
    default = false
) {
    compatibleWith(*SyncForRedditCompatible)

    execute {
        document("AndroidManifest.xml").use { document ->
            val application = document.getElementsByTagName("application").item(0) as Element

            val existing = application.getElementsByTagName("meta-data")
                .let { nodes -> (0 until nodes.length).map { nodes.item(it) as Element } }
                .firstOrNull { it.getAttribute("android:name") == DEACTIVATED }

            (existing ?: document.createElement("meta-data").also(application::appendChild)).apply {
                setAttribute("android:name", DEACTIVATED)
                setAttribute("android:value", "true")
            }
        }
    }
}
