
import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.provider.Settings

fun isAccessibilityServiceEnabled(
    context: Context,
    service: Class<out AccessibilityService>
): Boolean {

    // Read the global Accessibility setting from Android's secure settings.
    // This checks whether Accessibility is enabled on the device,
    // not whether our particular service is enabled.
    val accessibilityEnabled: Int = try {
        Settings.Secure.getInt(
            context.contentResolver,
            Settings.Secure.ACCESSIBILITY_ENABLED
        )
    } catch (e: Settings.SettingNotFoundException) {

        // The setting could not be found.
        // Print the exception for debugging and return false.
        e.printStackTrace()
        return false
    }

    // Continue only if Accessibility is globally enabled on the device.
    if (accessibilityEnabled == 1) {

        // Get the list of enabled Accessibility Services.
        // Android stores the enabled service names as a string
        // separated by colon (:) characters.
        val enabledServices = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        )

        // Make sure the list is not null or empty before checking it.
        if (!enabledServices.isNullOrEmpty()) {

            // Split the string into individual service names using ":".
            // Then check whether any entry matches our service.
            return enabledServices.split(":")
                .any {

                    // Compare the current service entry with the
                    // package name and fully qualified class name
                    // of the service we want to check.
                    it.equals(
                        "${context.packageName}/${service.name}",
                        ignoreCase = true
                    )
                }
        }
    }

    // Return false if Accessibility is disabled,
    // the enabled services list is empty,
    // or our service was not found in the list.
    return false
}
