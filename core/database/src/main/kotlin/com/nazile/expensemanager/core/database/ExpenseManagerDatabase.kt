package com.nazile.expensemanager.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nazile.expensemanager.core.database.dao.AccountDao
import com.nazile.expensemanager.core.database.dao.BudgetDao
import com.nazile.expensemanager.core.database.dao.CategoryDao
import com.nazile.expensemanager.core.database.dao.TransactionDao
import com.nazile.expensemanager.core.database.entity.AccountEntity
import com.nazile.expensemanager.core.database.entity.BudgetAccountEntity
import com.nazile.expensemanager.core.database.entity.BudgetCategoryEntity
import com.nazile.expensemanager.core.database.entity.BudgetEntity
import com.nazile.expensemanager.core.database.entity.CategoryEntity
import com.nazile.expensemanager.core.database.entity.TransactionEntity
import com.nazile.expensemanager.core.database.utils.AccountTypeConverter
import com.nazile.expensemanager.core.database.utils.CategoryTypeConverter
import com.nazile.expensemanager.core.database.utils.DateConverter
import com.nazile.expensemanager.core.database.utils.TransactionTypeConverter

/**
 * The Room database for this app
 */
@Database(
    entities = [
        CategoryEntity::class,
        TransactionEntity::class,
        AccountEntity::class,
        BudgetEntity::class,
        BudgetCategoryEntity::class,
        BudgetAccountEntity::class,
    ],
    version = 4,
    exportSchema = true,
)
@TypeConverters(
    DateConverter::class,
    TransactionTypeConverter::class,
    CategoryTypeConverter::class,
    AccountTypeConverter::class,
)
abstract class ExpenseManagerDatabase : RoomDatabase() {

    abstract fun categoryDao(): CategoryDao

    abstract fun transactionDao(): TransactionDao

    abstract fun accountDao(): AccountDao

    abstract fun budgetDao(): BudgetDao
}
