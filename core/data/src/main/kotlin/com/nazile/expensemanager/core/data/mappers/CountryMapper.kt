package com.nazile.expensemanager.core.data.mappers

import com.naveenapps.expensemanager.core.model.Country
import com.naveenapps.expensemanager.core.model.Currency


fun com.nazile.expensemanager.core.data.dto.CountryResponseDto.toDomainModel(): Country? {
    val currency = currencyResponseDto?.toDomainModel()

    currency ?: return null

    return Country(
        name = name ?: "",
        countryCode = countryCode ?: "",
        currencyCode = currencyCode ?: "",
        currency = currency,
    )
}

fun com.nazile.expensemanager.core.data.dto.CurrencyResponseDto.toDomainModel(): Currency {
    return Currency(
        name = name ?: "",
        symbol = symbol ?: "",
        code = code ?: ""
    )
}
