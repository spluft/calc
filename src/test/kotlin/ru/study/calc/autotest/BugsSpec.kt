package ru.study.calc.autotest

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe
import ru.study.calc.Calc
import ru.study.calc.FirstValue
import ru.study.calc.ResultValue
import ru.study.calc.SecondValue

class BugsSpec: FreeSpec() {
    init {

        "Сценарий: Вычитания нуля" - {
            lateinit var firstValue: FirstValue
            lateinit var secondValue: SecondValue
            "Подготовка данных" {
                firstValue = FirstValue(value = TEN)
                secondValue = SecondValue(value = ZERO)
            }

            lateinit var result: ResultValue
            "Выполнение целевого метода" {
                result = Calc().substract(firstValue, secondValue)
            }

            "Проверка" {
                val expectedValue = firstValue.value - secondValue.value
                result.value shouldBe expectedValue
            }
        }
    }
}