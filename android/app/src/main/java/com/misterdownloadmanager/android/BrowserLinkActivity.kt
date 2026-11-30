/* A moment in a process of its own, never seen: only a plain link (no type) tapped with
   MDM the browser reaches it, and it only hands the link to MainActivity and ends at
   once — the app runs first, then BrowserActivity opens the page, as before the fix.
   Put this next to MainActivity.kt (adjust the package to MDM's). */

package PUT_MDM_S_PACKAGE_HERE

import android.app.Activity
import android.content.Intent
import android.os.Bundle

class BrowserLinkActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(
            Intent(this, MainActivity::class.java).apply {
                action = intent.action
                data = intent.data
                putExtras(intent.extras ?: Bundle())
            },
        )
        finish()
    }
}
