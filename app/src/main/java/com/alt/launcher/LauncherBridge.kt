package com.alt.launcher

import android.app.Activity
import android.webkit.JavascriptInterface
import android.widget.Toast
import org.json.JSONObject

class LauncherBridge(private val activity: Activity) {

    @JavascriptInterface
    fun launchGame(payloadJson: String) {
        val data = JSONObject(payloadJson)
        val version = data.optString("version", "1.21.1")
        val loader = data.optString("loader", "Fabric")
        val ramMb = data.optInt("ramMb", 3072)

        activity.runOnUiThread {
            if (!hasRequiredRuntime(version)) {
                Toast.makeText(
                    activity,
                    "Kulang pa ang runtime/files para sa $version ($loader).",
                    Toast.LENGTH_LONG
                ).show()
                return@runOnUiThread
            }

            // Dito ikakabit ang aktwal na game runner / JVM launch intent
            Toast.makeText(
                activity,
                "Starting ALT LAUNCHER: $version $loader (${ramMb}MB)",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun hasRequiredRuntime(version: String): Boolean {
        val gameDir = activity.getExternalFilesDir("instances/$version") ?: return false
        return gameDir.exists()
    }
}
