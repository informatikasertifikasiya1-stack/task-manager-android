package com.nazile.expensemanager.core.data.mappers

import com.naveenapps.expensemanager.core.model.Category
import com.naveenapps.expensemanager.core.model.StoredIcon
import com.nazile.expensemanager.core.database.entity.CategoryEntity

fun Category.toEntityModel(): CategoryEntity {
    return CategoryEntity(
        id = id,
        name = name,
        type = type,
        iconName = storedIcon.name,
        iconBackgroundColor = storedIcon.backgroundColor,
        createdOn = createdOn,
        updatedOn = updatedOn,
    )
}

fun CategoryEntity.toDomainModel(): Category {
    return Category(
        id = id,
        name = name,
        type = type,
        storedIcon = StoredIcon(
            name = iconName,
            backgroundColor = iconBackgroundColor,
        ),
        createdOn = createdOn,
        updatedOn = updatedOn,
    )
}
