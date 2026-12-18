package com.alt.launcher

import android.app.Activity
import android.content.pm.ActivityInfo
import android.widget.Toast

object AltPlayHelper {
    fun onPlayClicked(
        activity: Activity,
        selectedVersion: String?,
        selectedAccount: Any?,
        startZalithGame: () -> Unit
    ) {
        activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE

        if (selectedAccount == null) {
            Toast.makeText(activity, "Mag-login muna sa Accounts bago mag-PLAY.", Toast.LENGTH_SHORT).show()
            return
        }
        if (selectedVersion.isNullOrBlank()) {
            Toast.makeText(activity, "Pumili muna ng version (hal. 1.21.1).", Toast.LENGTH_SHORT).show()
            return
        }

        startZalithGame()
    }
}
