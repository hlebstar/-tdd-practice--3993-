package com.example.demo
import com.example.demo.test.*
import com.sun.jdi.connect.Connector.Argument
import  org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import java.util.stream.Stream
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertNotEquals
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.api.Assertions.assertIterableEquals
import java.time.Duration.ofMillis
import org.junit.jupiter.api.assertTimeoutPreemptively as assertTimeoutPreemptively1
import java.time.Duration
import kotlin.io.encoding.ExperimentalEncodingApi

//
//class CalculatorTest {
//
//    @Test
//    fun testDivideBy2() {
//        val calculator = Calculator()
//        val result = calculator.parse("2 / 2")
//        assertEquals(1, result)
//    }
//
//    @Test
//    fun testDivideBy3() {
//        val calculator = Calculator()
//        val result = calculator.parse("2 + 2")
//        assertEquals(4, result)
//    }
//
//    @Test
//    fun testDivideBy4() {
//        val calculator = Calculator()
//        val result = calculator.parse("2 - 2")
//        assertEquals(0, result)
//    }
//
//    @ParameterizedTest
//    @MethodSource("provideTestData")
//    fun `test parse function`(input: String, expected: Int) {
//        val calculator = Calculator()
//        assertEquals(expected, calculator.parse(input))
//    }
//
//    @ParameterizedTest
//    @MethodSource("provideIncorrectResults")
//    fun `test results are not equal`(input: String, incorrectExpected: Int) {
//        val calculator = Calculator()
//        assertNotEquals(incorrectExpected, calculator.parse(input))
//    }
//
//
//    companion object {
//        @JvmStatic
//        fun provideTestData(): Stream<Arguments> {
//            return Stream.of(
//                Arguments.of("2 * 3", 6),
//                Arguments.of("10 / 2", 5),
//                Arguments.of("5 + 5", 10),
//                Arguments.of("10 - 4", 6),
//            )
//        }
//
//        @JvmStatic
//        fun provideIncorrectResults(): Stream<Arguments> {
//            return Stream.of(
//                Arguments.of("10 + 5", 14),
//                Arguments.of("2 * 2", 5),
//                Arguments.of("10 - 3", 0)
//            )
//        }
//    }

//}
class PatternMatcherTest {

    @ParameterizedTest(name = "Позитив: {0} ~ {1}")
    @CsvSource(
        "abc, a?c",
        "cat, c?t",
        "bom, b?m"
    )
    fun matchesPattern_positive_cases(text: String, pattern: String) {
        assertTrue(PatternMatcher.matchesPattern(text, pattern))
    }

    @ParameterizedTest(name = "Негатив: {0} ~ {1}")
    @CsvSource(
        "abc, a?b",
        "kotlin, k?t?l?n",
        "kotlin, k?t?l?k"
    )
    fun matchesPattern_negative_cases(text: String, pattern: String) {
        assertFalse(PatternMatcher.matchesPattern(text, pattern))
    }

    class LuckyTicketTest {

        @ParameterizedTest
        @CsvSource(
            "123321, true",
            "000000, true",
            "999999, true",
            "123456, false",
            "100001, true",
            "123, false"
        )
        fun testIsLucky(number: Int, expected: Boolean) {
            assertEquals(expected, isLucky(number))
        }
    }

    class PalindromeTest {

        @ParameterizedTest
        @CsvSource(
            "121, 123, true",
            "100, 555, true",
            "121, 121, true",
            "123, 456, false",
            "7, 10, true",
            "12321, 99, true"
        )
        fun testCheckTwoNumbers(num1: Int, num2: Int, expected: Boolean) {
            assertEquals(expected, checkTwoNumbers(num1, num2))
        }
    }



}


class NameServiceTest {

    private val nameService = NameService()

    @Test
    fun `getNames should return expected names in correct order`() {
        val expected = listOf("Anna", "Ben", "Carl")
        val actual = nameService.getNames()
        //сравниваем списки
        assertIterableEquals(expected, actual, "Списки имен должны быть идентичны и в одном порядке")
    }
}


class LogServiceTest {

    @Test
    fun `test getLogs matches specific patterns`() {
        val service = LogService()

        val expectedPatterns = listOf(
            """TAG: /.*/""",
            "LEVEL: error",
            """(?i)TIME: \d{2}:\d{2}"""
        )

        val actualLogs = service.getLogs()
        assertLinesMatch(expectedPatterns, actualLogs)
    }
}

class CalcTest {
    val c = Calc()

    @Test
    fun test() {
        //время выполнения
        assertTimeout(ofMillis(100)) {
            c.sum(1_000_000)
        }
    }
}


class TaskTest {
    val t = Task()
    @OptIn(ExperimentalEncodingApi::class)
    @Test
    fun test() {
        assertTimeoutPreemptively(Duration.ofMillis(200)) {
            t.heavyTask()
        }
    }

}

class UserServiceTest {
    private val service = UserService()

    @Test
    fun `search in empty list should return null`() {
        val result = service.findByName(" bob")
        assertNull(result, "результат поиска = null")
    }
}

class UserFactoryTest {
    private val factory = UserFactory()

    @Test
    fun `user should not be null after creation`() {
        val result = factory.createUser("ОлегМангол")
        assertNotNull(result, "возвращает обьект а не null")
    }
}


class SorterTest {
    private val sorter = Sorter()

    @Test
    fun `test array sorting`() {
        val input = intArrayOf(3, 1, 2)
        val expected = intArrayOf(1, 2, 3)
        sorter.sortAsc(input)
        assertArrayEquals(expected, input, "массив  отсортирован по возрастанию")
    }
}

class CalculatorTest {

val calculator = Calculator()
    @Test
    fun testDivideByZero() {
        assertThrows(ArithmeticException::class.java) {
            val a = 10
            val b = 0
            a / b
        }
    }
}

class RectangleTest {
    private val rect = Rectangle()

    @Test
    fun `test rectangle properties`() {
        val w = 4
        val h = 5
        //если одна не сработает вторая всё равно выполнится
        assertAll("e",
            { assertEquals(20, rect.area(w, h), "Площадь должна быть 20") },
            { assertEquals(18, rect.perimeter(w, h), "Периметр должен быть 18") }
        )
    }
}