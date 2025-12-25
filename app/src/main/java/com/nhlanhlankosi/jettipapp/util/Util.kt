package com.nhlanhlankosi.jettipapp.util

import androidx.compose.runtime.MutableState

fun calculateTotalTip(totalBill: Double, tipPercentage: Int): Double {
    return if (totalBill > 1 && totalBill.toString().isNotEmpty()) {
        (totalBill * tipPercentage) / 100
    } else {
        0.0
    }
}

fun calculateTotalPerPerson(
    totalBillState: MutableState<String>,
    splitBy: Int,
    tipPercentage: Int
): Double {
    val bill = calculateTotalTip(
        totalBill = totalBillState.value.toDouble(),
        tipPercentage = tipPercentage
    ) + totalBillState.value.toDouble()

    return (bill / splitBy)
}