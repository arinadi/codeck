package com.droiddeck.launcher.codeck

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.droiddeck.launcher.BuildConfig
import java.io.File
import java.util.Properties
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = android.app.Application::class)
class CodeckIdentityTest {
    private val identity: Properties by lazy {
        // Gradle runs unit tests from the module directory; the file sits at the repository root.
        val file = generateSequence(File(System.getProperty("user.dir")).absoluteFile) { it.parentFile }
            .map { File(it, "codeck.properties") }
            .first { it.isFile }
        Properties().apply { file.inputStream().use(::load) }
    }

    private fun label(): String {
        val context = ApplicationProvider.getApplicationContext<Context>()
        return context.packageManager.getApplicationLabel(context.applicationInfo).toString()
    }

    @Test fun test_R3_TC_001_appIdComesFromCodeckProperties() {
        assertEquals(identity.getProperty("codeck.applicationId"), BuildConfig.APPLICATION_ID)
    }

    @Test fun test_R3_TC_002_labelIsCodeckNameInDefaultLocale() {
        assertEquals(identity.getProperty("codeck.appName"), label())
    }

    @Test @Config(qualifiers = "de")
    fun test_R3_TC_003_labelIsCodeckNameInTranslatedLocale() {
        assertEquals(identity.getProperty("codeck.appName"), label())
    }
}
