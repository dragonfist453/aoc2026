package day3

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String): List<List<Char>> = File(fileName).readLines().map { it.map { c -> c } }

    @Test
    fun `part1 solves correctly for all test inputs`() {
        val inputSolutionMap = mapOf(
            "test/day3/part1/test_input1a" to 1,
            "test/day3/part1/test_input1b" to 1,
            "test/day3/part1/test_input1c" to 1,
            "test/day3/part1/test_input1d" to 1,
            "test/day3/part1/test_input2a" to 2,
            "test/day3/part1/test_input2b" to 2,
            "test/day3/part1/test_input2c" to 2,
            "test/day3/part1/test_input2d" to 2,
            "test/day3/part1/test_input5" to 5,
            "test/day3/part1/test_input30" to 30,
        )

        for ((fileName, expected) in inputSolutionMap) {
            println("Testing $fileName")
            val input = parseInput(fileName)
            val solution = Solution.part1(input)
            assertEquals(expected, solution)
            println("$fileName passed!")
            println()
        }
    }

    @Test
    fun `solves part 1 complex input`() {
        val input = parseInput("test/day3/input")
        val solution = Solution.part1(input)

        println("Solution is $solution")
    }

    @Test
    fun `part2 solves correctly for all test inputs`() {
        val inputSolutionMap = mapOf(
            "test/day3/part2/test_input1a" to 1,
            "test/day3/part2/test_input1b" to 1,
            "test/day3/part2/test_input1c" to 1,
            "test/day3/part2/test_input1d" to 1,
            "test/day3/part2/test_input6a" to 6,
            "test/day3/part2/test_input6b" to 6,
            "test/day3/part2/test_input5" to 5,
            "test/day3/part2/test_input196" to 196,
        )

        for ((fileName, expected) in inputSolutionMap) {
            println("Testing $fileName")
            val input = parseInput(fileName)
            val solution = Solution.part2(input)
            assertEquals(expected, solution)
            println("$fileName passed!")
            println()
        }
    }

    @Test
    fun `solves part 2 complex input`() {
        val input = parseInput("test/day3/input")
        val solution = Solution.part2(input)

        println("Solution is $solution")
    }
}