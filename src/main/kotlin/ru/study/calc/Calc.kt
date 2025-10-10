package ru.study.calc

class Calc {
    fun add(a: FirstValue, b: SecondValue): ResultValue = ResultValue(a.value + b.value)

    fun substract(a: FirstValue, b: SecondValue): ResultValue = ResultValue(a.value - b.value)
}