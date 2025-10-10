package ru.study.calc.autotest

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.next
import ru.study.calc.Calc
import ru.study.calc.FirstValue
import ru.study.calc.ResultValue
import ru.study.calc.SecondValue

class PositiveSpec: FreeSpec() {
    init {
        "Сценарий: Сложение" - {
            lateinit var a: FirstValue
            lateinit var b: SecondValue
            "Подготовка данных" {
                a = FirstValue(value = Arb.int().next())
                b = SecondValue(value = Arb.int().next())
            }

            lateinit var result: ResultValue
            "Выполнение целевого метода" {
                result = Calc().add(a, b)
            }

            "Проверка" {
                val expectedValue = a.value + b .value
                result.value shouldBe expectedValue
            }
        }

        "Сценарий: Вычитание" - {
            lateinit var a: FirstValue
            lateinit var b: SecondValue
            "Подготовка данных" {
                a = FirstValue(value = Arb.int().next())
                b = SecondValue(value = Arb.int().next())
            }
            lateinit var result: ResultValue
            "Выполнение целевого метода" {
                result = Calc().substract(a, b)
            }
            "Проверка" {
                val expectedValue = a.value - b .value
                result.value shouldBe expectedValue
            }
        }
    }
}