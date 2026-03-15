package com.nazile.expensemanager.core.data.di

import android.app.Activity
import com.naveenapps.expensemanager.core.repository.ActivityComponentProvider
import com.naveenapps.expensemanager.core.repository.BackupRepository
import com.naveenapps.expensemanager.core.repository.ShareRepository
import com.nazile.expensemanager.core.database.ExpenseManagerDatabase
import de.raphaelebner.roomdatabasebackup.core.RoomBackup
import org.koin.androidx.scope.dsl.activityScope
import org.koin.dsl.module

val ActivityModule = module {
    activityScope {
        scoped { RoomBackup(context = get<Activity>()) }
        scoped<BackupRepository> {
            _root_ide_package_.com.nazile.expensemanager.core.data.repository.BackupRepositoryImpl(
                roomBackup = get<RoomBackup>(),
                database = get<ExpenseManagerDatabase>()
            )
        }
        scoped<ShareRepository> {
            _root_ide_package_.com.nazile.expensemanager.core.data.repository.ShareRepositoryImpl(
                context = get<Activity>(),
                firebaseSettingsRepository = get()
            )
        }
        scoped<ActivityComponentProvider> {
            val backupRepository: BackupRepository = get()
            val shareRepository: ShareRepository = get()

            return@scoped object : ActivityComponentProvider {
                override fun getBackupRepository() = backupRepository
                override fun getShareRepository() = shareRepository
            }
        }
    }
}

