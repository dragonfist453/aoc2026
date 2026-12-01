package day1

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String): List<Int> = File(fileName).readLines().map { it.toInt() }

    @Test
    fun `basic example solves to 193050`() {
        val input = parseInput("test/day1/test_input")

        val answer = Solution.solve(input)
        assertEquals(193050, answer)
    }

    @Test
    fun `solve complex example`() {
        val input = parseInput("test/day1/input")

        val answer = Solution.solve(input)
        println("Solution is $answer")
    }
}