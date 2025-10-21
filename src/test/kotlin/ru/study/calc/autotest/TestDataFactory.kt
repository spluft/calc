package ru.study.calc.autotest

import io.kotest.property.Arb
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.long
import io.kotest.property.arbitrary.next
import ru.study.calc.FirstValue
import ru.study.calc.SecondValue

class TestDataFactory() {
    fun createRandomValue(): Int = Arb.int().next()

    fun createFirstValue(): FirstValue = FirstValue(createRandomValue())
    fun createSecondValue(): SecondValue = SecondValue(createRandomValue())
}