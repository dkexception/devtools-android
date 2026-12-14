package io.github.dkexception.devtools.tools

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent

/**
 * Launches Android's hidden Phone/Radio Info screen (`*#*#4636#*#*` -> Phone information),
 * which allows selecting the SIM slot and preferred radio/antenna network mode.
 */
object RadioInfoLauncher {

    internal val candidateComponents: List<ComponentName> = listOf(
        // Android 11+ (AOSP, Pixel, and most modern OEMs)
        ComponentName("com.android.phone", "com.android.phone.settings.RadioInfo"),
        // Legacy AOSP / certain OEM skins
        ComponentName("com.android.settings", "com.android.settings.RadioInfo"),
        // Testing menu fallback containing "Phone information"
        ComponentName("com.android.settings", "com.android.settings.TestingSettings"),
        ComponentName("com.android.phone", "com.android.phone.TestingSettings"),
    )

    /**
     * Attempts to open the hidden Radio Info activity.
     *
     * @return `true` if one of the candidate activities was launched, `false` if none could be opened.
     */
    fun launch(context: Context): Boolean {
        for (component in candidateComponents) {
            val intent = createIntent(context, component)
            try {
                context.startActivity(intent)
                return true
            } catch (_: ActivityNotFoundException) {
                // Try next known component path
            } catch (_: SecurityException) {
                // Activity is not exported or restricted on this firmware; try next fallback
            }
        }
        return false
    }

    internal fun createIntent(context: Context, component: ComponentName): Intent {
        return Intent(Intent.ACTION_MAIN).apply {
            this.component = component
            if (context !is Activity) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
    }
}
