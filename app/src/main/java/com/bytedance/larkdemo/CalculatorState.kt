package com.bytedance.larkdemo

data class CalculatorState(
    val number1: String = "",
    val number2: String = "",
    val operation: CalculatorOperations? = null     //初始化为 null
)
