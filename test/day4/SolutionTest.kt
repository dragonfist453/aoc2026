package day4

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String) = File(fileName).readLines()

    @Test
    fun `validate part1 examples 1 by 1`() {
        val input = parseInput("test/day4/part1/sample_input")

        val lineSolutionMap = mapOf(
            input[0] to 3,
            input[1] to 2,
            input[2] to 5,
            input[3] to 4,
            input[4] to 1,
            input[5] to 1
        )

        for ((barcode, expected) in lineSolutionMap) {
            val solution = Solution.instructionCost(barcode)
            assertEquals(expected, solution, "Failed for $barcode. Returned: $solution. Expected: $expected")
        }
    }

    @Test
    fun `solve complex input part 1`() {
        val input = parseInput("test/day4/input")

        val solution = Solution.part1(input)

        println("Part 1: $solution")
    }

    @Test
    fun `validate part2 example`() {
        val input = parseInput("test/day4/part2/sample_input").fold("", { acc, line -> acc + line})

        val solution = Solution.part2(input)

        assertEquals(16, solution)
    }

    @Test
    fun `solve complex input part 2`() {
        val input = parseInput("test/day4/input").fold("", { acc, line -> acc + line})

        val solution = Solution.part2(input)

        println("Part 2: $solution")
    }
}