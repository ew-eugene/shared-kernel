package com.rodwan.sharedkernel.domain.valueobjects

data class Address(
    val street: String,
    val city: String,
    val state: String,
    val country: String,
    val postalCode: String,
    val apartmentNumber: String? = null,
) {
    init {
        require(street.isNotBlank()) { "Street cannot be blank" }
        require(city.isNotBlank()) { "City cannot be blank" }
        require(country.isNotBlank()) { "Country cannot be blank" }
        require(postalCode.isNotBlank()) { "Postal code cannot be blank" }
        require(apartmentNumber == null || apartmentNumber.isNotBlank()) { "Apartment number cannot be blank" }
    }

    fun isSameCountry(other: Address): Boolean = country == other.country
}
