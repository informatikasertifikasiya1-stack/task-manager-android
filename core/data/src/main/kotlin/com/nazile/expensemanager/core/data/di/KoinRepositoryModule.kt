package com.nazile.expensemanager.core.data.di

import com.naveenapps.expensemanager.core.repository.AccountRepository
import com.naveenapps.expensemanager.core.repository.AnalyticsRepository
import com.naveenapps.expensemanager.core.repository.BudgetRepository
import com.naveenapps.expensemanager.core.repository.CategoryRepository
import com.naveenapps.expensemanager.core.repository.CountryRepository
import com.naveenapps.expensemanager.core.repository.CurrencyRepository
import com.naveenapps.expensemanager.core.repository.DateRangeFilterRepository
import com.naveenapps.expensemanager.core.repository.DevicePropertyRepository
import com.naveenapps.expensemanager.core.repository.ExportRepository
import com.naveenapps.expensemanager.core.repository.FeedbackRepository
import com.naveenapps.expensemanager.core.repository.FirebaseSettingsRepository
import com.naveenapps.expensemanager.core.repository.JsonConverterRepository
import com.naveenapps.expensemanager.core.repository.ReminderTimeRepository
import com.naveenapps.expensemanager.core.repository.SettingsRepository
import com.naveenapps.expensemanager.core.repository.ShareRepository
import com.naveenapps.expensemanager.core.repository.ThemeRepository
import com.naveenapps.expensemanager.core.repository.TransactionRepository
import com.naveenapps.expensemanager.core.repository.VersionCheckerRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val RepositoryModule = module {
    single<ThemeRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.ThemeRepositoryImpl(
            dataStore = get(),
            versionCheckerRepository = get(),
            dispatchers = get()
        )
    }
    single<AnalyticsRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.AnalyticsRepositoryImpl(
            firebaseAnalytics = get(),
            devicePropertyRepository = get()
        )
    }
    single<JsonConverterRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.JsonConverterRepositoryImpl(
            gson = get(),
            appCoroutineDispatchers = get()
        )
    }
    single<CountryRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.CountryRepositoryImpl(
            context = androidContext(),
            jsonConverterRepository = get(),
            dispatchers = get()
        )
    }
    single<CurrencyRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.CurrencyRepositoryImpl(
            dispatchers = get(),
            dataStore = get(),
            numberFormatRepository = get(),
        )
    }
    single<DevicePropertyRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.DevicePropertyRepositoryImpl(
            androidContext()
        )
    }
    single<FeedbackRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.FeedbackRepositoryImpl(
            feedbackDataStore = get()
        )
    }
    single<FirebaseSettingsRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.FirebaseSettingsRepositoryImpl(
            firebaseRemoteConfig = get()
        )
    }
    single<VersionCheckerRepository> { _root_ide_package_.com.nazile.expensemanager.core.data.repository.VersionCheckerRepositoryImpl() }

    single<AccountRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.AccountRepositoryImpl(
            accountDao = get(),
            dispatchers = get()
        )
    }
    single<BudgetRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.BudgetRepositoryImpl(
            budgetDao = get(),
            dispatchers = get()
        )
    }
    single<DateRangeFilterRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.DateRangeFilterRepositoryImpl(
            dataStore = get(),
            dispatcher = get()
        )
    }
    single<ExportRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.ExportRepositoryImpl(
            context = androidContext(),
            dispatchers = get()
        )
    }
    single<ReminderTimeRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.ReminderTimeRepositoryImpl(
            dataStore = get(),
            dispatchers = get()
        )
    }
    single<SettingsRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.SettingsRepositoryImpl(
            dataStore = get(),
            dispatchers = get()
        )
    }
    single<ShareRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.ShareRepositoryImpl(
            context = androidContext(),
            firebaseSettingsRepository = get()
        )
    }
    single<TransactionRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.TransactionRepositoryImpl(
            transactionDao = get(),
            accountDao = get(),
            categoryDao = get(),
            dispatchers = get()
        )
    }
    single<CategoryRepository> {
        _root_ide_package_.com.nazile.expensemanager.core.data.repository.CategoryRepositoryImpl(
            categoryDao = get(),
            dispatchers = get()
        )
    }
}
