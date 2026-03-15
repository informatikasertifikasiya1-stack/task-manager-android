package com.nazile.expensemanager.core.data.mappers

import com.naveenapps.expensemanager.core.model.Budget
import com.nazile.expensemanager.core.database.entity.BudgetEntity

fun Budget.toEntityModel(): BudgetEntity {
    return BudgetEntity(
        id = id,
        amount = amount,
        selectedMonth = selectedMonth,
        isAllCategoriesSelected = isAllCategoriesSelected,
        isAllAccountsSelected = isAllAccountsSelected,
        createdOn = createdOn,
        updatedOn = updatedOn,
    )
}

fun BudgetEntity.toDomainModel(categories: List<String>, accounts: List<String>): Budget {
    return Budget(
        id = id,
        amount = amount,
        selectedMonth = selectedMonth,
        categories = categories,
        accounts = accounts,
        isAllCategoriesSelected = isAllCategoriesSelected,
        isAllAccountsSelected = isAllAccountsSelected,
        createdOn = createdOn,
        updatedOn = updatedOn,
    )
}
