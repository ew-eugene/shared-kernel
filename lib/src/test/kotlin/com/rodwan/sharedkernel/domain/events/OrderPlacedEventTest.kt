package com.rodwan.sharedkernel.domain.events

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.rodwan.sharedkernel.domain.valueobjects.Address
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class OrderPlacedEventTest {
    private val mapper = jacksonObjectMapper().registerModule(JavaTimeModule())

    @Test
    fun `reads an event written before apartment numbers existed`() {
        val json =
            """
            {
              "eventId": "7f1c1a52-6f0e-4c0b-9a53-0d6a3f1f2b11",
              "occurredOn": "2025-12-01T10:15:30",
              "orderNumber": "ORD-1",
              "customerId": "customer-1",
              "shippingAddress": {
                "street": "1 Main St",
                "city": "Springfield",
                "state": "IL",
                "country": "US",
                "postalCode": "62701"
              },
              "items": [{"productId": "p-1", "productName": "Book", "quantity": 2}]
            }
            """.trimIndent()

        val event = mapper.readValue<OrderPlacedEvent>(json)

        assertEquals("1 Main St", event.shippingAddress.street)
        assertNull(event.shippingAddress.apartmentNumber)
    }

    @Test
    fun `keeps the apartment number through JSON`() {
        val event =
            OrderPlacedEvent(
                orderNumber = "ORD-1",
                customerId = "customer-1",
                shippingAddress = Address("1 Main St", "Springfield", "IL", "US", "62701", "4B"),
                items = listOf(OrderItemData("p-1", "Book", 2)),
            )

        assertEquals(event, mapper.readValue<OrderPlacedEvent>(mapper.writeValueAsString(event)))
    }
}
