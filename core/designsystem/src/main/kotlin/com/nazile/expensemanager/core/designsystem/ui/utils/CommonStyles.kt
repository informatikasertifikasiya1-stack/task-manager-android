package com.nazile.expensemanager.core.designsystem.ui.utils

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private const val COMMON_PADDING = 16

private const val SMALL_ICON_SIZE = 24
private const val ICON_SIZE = 36
private const val COLOR_ICON_SIZE = 72

val SmallIconSpecModifier = Modifier
    .size(_root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.SMALL_ICON_SIZE.dp)

val IconSpecModifier = Modifier
    .size(_root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.ICON_SIZE.dp)

val ItemSpecModifier = Modifier
    .padding(
        start = _root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.COMMON_PADDING.dp,
        end = _root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.COMMON_PADDING.dp,
        top = (_root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.COMMON_PADDING / 1.25).dp,
        bottom = (_root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.COMMON_PADDING / 1.25).dp,
    )
    .wrapContentHeight()
    .fillMaxWidth()

val ColorIconSpecModifier = Modifier
    .height(_root_ide_package_.com.nazile.expensemanager.core.designsystem.ui.utils.COLOR_ICON_SIZE.dp)
