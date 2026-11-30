/* A moment in a process of its own, never seen: only a plain link (no type) tapped with
   MDM the browser reaches it, and it only hands the link to MainActivity and ends at
   once — the app runs first, then BrowserActivity opens the page, as before the fix.

   Place at: android/app/src/main/java/com/misterdownloadmanager/android/BrowserLinkActivity.kt

   Note: MainActivity is addressed by its manifest name ("com.misterdownloadmanager.android.MainActivity",
   what ".MainActivity" in AndroidManifest.xml means), not by a Kotlin class reference — so this
   compiles even if MainActivity is Java, or lives in another module. */

package com.misterdownloadmanager.android

import android.app.Activity
import android.content.Intent
import android.os.Bundle

class BrowserLinkActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // A copy of the received intent (action, data, extras) aimed at MainActivity.
        startActivity(
            Intent(intent).setClassName(
                packageName,
                "com.misterdownloadmanager.android.MainActivity",
            ),
        )
        finish()
    }
}
