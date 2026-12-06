package day5

import kotlin.test.Test
import kotlin.test.assertEquals

class ButtonTest {
    @Test
    fun `inputs map correctly to right button`() {
        val inputExpectedMap = mapOf(
            "[9]" to AppendWith('9'),
            "[*9]" to MultiplyBy('9'),
            "[/9]" to DivideBy('9'),
            "[1->2]" to ReplaceAWithB('1', '2'),
            "[oct]" to ToOctal,
            "[bksp]" to Backspace,
        )

        for ((input, expected) in inputExpectedMap) {
            assertEquals(expected, Button.fromString(input))
        }
    }
}