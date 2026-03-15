package com.nazile.expensemanager.core.designsystem.components

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val CommonViewModelModule = module {
    viewModel {
        _root_ide_package_.com.nazile.expensemanager.core.designsystem.components.IconSelectionViewModel()
    }
}