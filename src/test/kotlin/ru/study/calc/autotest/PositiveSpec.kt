package ru.study.calc.autotest

import io.kotest.core.spec.style.FreeSpec
import io.kotest.data.row
import io.kotest.matchers.shouldBe
import io.kotest.property.forAll
import ru.study.calc.Calc
import ru.study.calc.FirstValue
import ru.study.calc.ResultValue
import ru.study.calc.SecondValue

class PositiveSpec: FreeSpec() {
    init {
        lateinit var factoryTestData: TestDataFactory

        forAll(
            row(factoryTestData.createFirstValue(), factoryTestData.createSecondValue()),
            row(factoryTestData.createFirstValue(), factoryTestData.createSecondValue()),
            row(factoryTestData.createFirstValue(), factoryTestData.createSecondValue())
        ) { firstValue: FirstValue, secondValue: SecondValue ->
            "Сценарий: Сложение со значниями: ${firstValue.value} и ${secondValue.value}" - {
                lateinit var result: ResultValue
                "Выполнение целевого метода" {
                    result = Calc().add(firstValue, secondValue)
                }

                "Проверка" {
                    val expectedValue = firstValue.value + secondValue.value
                    result.value shouldBe expectedValue
                }
            }
        }

        "Сценарий: Вычитание" - {
            lateinit var firstValue: FirstValue
            lateinit var secondValue: SecondValue
            "Подготовка данных" {
                firstValue = FirstValue(value = factoryTestData.createRandomValue())
                secondValue = SecondValue(value = factoryTestData.createRandomValue())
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