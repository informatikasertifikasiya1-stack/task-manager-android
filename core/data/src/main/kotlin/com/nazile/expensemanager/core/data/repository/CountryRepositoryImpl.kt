package com.nazile.expensemanager.core.data.repository

import android.content.Context
import com.naveenapps.expensemanager.core.model.Country
import com.naveenapps.expensemanager.core.repository.CountryRepository
import com.naveenapps.expensemanager.core.repository.JsonConverterRepository
import com.nazile.expensemanager.core.common.utils.AppCoroutineDispatchers
import com.nazile.expensemanager.core.data.mappers.toDomainModel
import com.nazile.expensemanager.core.data.utils.convertFileToString
import kotlinx.coroutines.withContext

/**
 * Repository Implementation. Which carries the information about how we are reading the countries
 * information from the json files.
 */
class CountryRepositoryImpl(
    private val context: Context,
    private val jsonConverterRepository: JsonConverterRepository,
    private val dispatchers: AppCoroutineDispatchers
) : CountryRepository {

    override suspend fun readCountries(): List<Country> = withContext(dispatchers.io) {
        return@withContext context.convertFileToString(fileName = "countries.json")
            ?.let { jsonString ->
                return@let (jsonConverterRepository.fromJsonToObject(
                    jsonString,
                    _root_ide_package_.com.nazile.expensemanager.core.data.dto.CountriesResponseDto::class.java
                ) as? com.nazile.expensemanager.core.data.dto.CountriesResponseDto)?.counties?.mapNotNull {
                    it.toDomainModel()
                }
            } ?: emptyList()
    }
}