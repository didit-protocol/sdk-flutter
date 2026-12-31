package me.didit.sdk.sdk_flutter_example

import android.content.res.Configuration
import android.view.View
import androidx.test.platform.app.InstrumentationRegistry
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

// Run :app:connectedDebugAndroidTest with and without -PexampleLocales=en,he.
class LocaleResourcesTest {
    @Test
    fun hebrewWelcomeTitleAndDirection() {
        val app = InstrumentationRegistry.getInstrumentation().targetContext
        val title = app.resources.getIdentifier("didit_start_title", "string", app.packageName)
        fun localized(code: String) = app.createConfigurationContext(
            Configuration(app.resources.configuration).apply {
                setLocale(Locale.forLanguageTag(code))
            }
        ).resources

        val selected = InstrumentationRegistry.getArguments().getString("exampleLocales")
            .orEmpty().split(",").filter { it.isNotBlank() }
        val english = localized("en").getString(title)
        val hebrew = localized("he")
        if (selected.isEmpty() || "he" in selected || "iw" in selected) {
            assertEquals("אמת את זהותך", hebrew.getString(title))
        } else {
            assertEquals(english, hebrew.getString(title))
        }
        assertEquals(View.LAYOUT_DIRECTION_RTL, hebrew.configuration.layoutDirection)

        // An ignored filter would also pass the Hebrew assertions for en,he.
        val spanish = localized("es").getString(title)
        if (selected.isEmpty() || "es" in selected) {
            assertNotEquals(english, spanish)
        } else {
            assertEquals(english, spanish)
        }
    }
}
