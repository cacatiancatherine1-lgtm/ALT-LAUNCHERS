package com.alt.launcher

import android.app.Activity
import android.app.AlertDialog
import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

object UpdateChecker {
    private const val MANIFEST_URL = "https://raw.githubusercontent.com/YOUR_USER/alt-launcher/main/update.json"

    fun checkForUpdate(activity: Activity, currentVersionCode: Int) {
        thread {
            try {
                val conn = (URL(MANIFEST_URL).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 8000
                    readTimeout = 8000
                }
                val raw = conn.inputStream.bufferedReader().use { it.readText() }
                conn.disconnect()

                val json = JSONObject(raw)
                val remoteCode = json.optInt("versionCode", currentVersionCode)
                val remoteName = json.optString("versionName", "")
                val apkUrl = json.optString("apkUrl", "")
                val notes = json.optString("changelog", "New ALT LAUNCHER build available.")
                val force = json.optBoolean("forceUpdate", false)

                if (remoteCode > currentVersionCode && apkUrl.isNotBlank()) {
                    activity.runOnUiThread {
                        AlertDialog.Builder(activity)
                            .setTitle("ALT LAUNCHER $remoteName")
                            .setMessage(notes)
                            .setCancelable(!force)
                            .setPositiveButton("Update") { _, _ ->
                                val req = DownloadManager.Request(Uri.parse(apkUrl))
                                    .setTitle("ALT LAUNCHER $remoteName")
                                    .setDescription("Downloading launcher update...")
                                    .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                                    .setDestinationInExternalPublicDir(
                                        Environment.DIRECTORY_DOWNLOADS,
                                        "alt-launcher-$remoteName.apk"
                                    )
                                val dm = activity.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
                                dm.enqueue(req)
                            }
                            .apply { if (!force) setNegativeButton("Later", null) }
                            .show()
                    }
                }
            } catch (_: Exception) {
                // Ignore network errors on startup
            }
        }
    }
}
