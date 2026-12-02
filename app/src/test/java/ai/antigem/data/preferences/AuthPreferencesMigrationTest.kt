package ai.antigem.data.preferences

import org.junit.Assert.assertEquals
import org.junit.Test

class AuthPreferencesMigrationTest {
    @Test
    fun migratesPreviousDebugLoopbackPorts() {
        if (!ai.antigem.BuildConfig.DEBUG) return

        assertEquals("http://127.0.0.1:1268", AuthPreferences.migrateBridgeUrl("http://127.0.0.1:1238"))
        assertEquals("http://127.0.0.1:1269", AuthPreferences.migrateHubUrl("http://127.0.0.1:1239"))
    }

    @Test
    fun keepsCustomEndpointsUnchanged() {
        assertEquals("https://bridge.example.com", AuthPreferences.migrateBridgeUrl("https://bridge.example.com"))
        assertEquals("http://127.0.0.1:1236", AuthPreferences.migrateBridgeUrl("http://127.0.0.1:1236"))
    }
}
