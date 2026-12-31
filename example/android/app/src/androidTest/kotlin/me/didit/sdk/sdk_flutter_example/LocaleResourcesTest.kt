package me.didit.sdk.sdk_flutter_example

import android.content.res.Configuration
import android.view.View
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

// Run :app:connectedDebugAndroidTest with and without -PexampleLocales=en,he.
class LocaleResourcesTest {
    @Test
    fun hebrewWelcomeTitleAndDirection() {
        val app = InstrumentationRegistry.getInstrumentation().targetContext
        val configuration = Configuration(app.resources.configuration).apply {
            setLocale(Locale.forLanguageTag("he"))
        }
        val resources = app.createConfigurationContext(configuration).resources
        val title = resources.getIdentifier("didit_start_title", "string", app.packageName)
        assertEquals("אמת את זהותך", resources.getString(title))
        assertEquals(View.LAYOUT_DIRECTION_RTL, resources.configuration.layoutDirection)
    }
}
