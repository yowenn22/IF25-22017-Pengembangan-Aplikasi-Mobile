package com.itera.pam.p11.solusi

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

// Solusi 2: Test Double — Fake ClockProvider.
// Versi lengkap dari latihan/SessionLoggerTest.kt — sama persis, beda paket.
class FakeClockProvider(val source: TestTimeSource = TestTimeSource()) :
    ClockProvider, TimeSource by source

class SessionLoggerTest {

    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        // Arrange
        val fakeClock = FakeClockProvider()
        val logger = SessionLogger(fakeClock)

        // Act
        logger.startSession()
        fakeClock.source += 5.seconds

        // Assert
        assertEquals(5.seconds, logger.endSession())
    }
}
