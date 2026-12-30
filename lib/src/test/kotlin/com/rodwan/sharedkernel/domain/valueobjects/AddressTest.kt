package com.rodwan.sharedkernel.domain.valueobjects

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class AddressTest {
    private val address =
        Address(
            street = "1 Main St",
            city = "Springfield",
            state = "IL",
            country = "US",
            postalCode = "62701",
        )

    @Test
    fun `apartment number is null when not given`() {
        assertNull(address.apartmentNumber)
    }

    @Test
    fun `keeps the apartment number`() {
        assertEquals("4B", address.copy(apartmentNumber = "4B").apartmentNumber)
    }

    @Test
    fun `rejects a blank apartment number`() {
        val error = assertFailsWith<IllegalArgumentException> { address.copy(apartmentNumber = " ") }

        assertEquals("Apartment number cannot be blank", error.message)
    }
}
