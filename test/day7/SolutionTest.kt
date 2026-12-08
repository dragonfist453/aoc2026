package day7

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String) = File(fileName).readLines().map { line -> Instruction.fromString(line) }

    @Test
    fun `solves part 1 for sample`() {
        val input = parseInput("test/day7/sample_input")

        val solution = Solution.part1(input)

        assertEquals(Coordinate(10185, 13797), solution)
    }

    @Test
    fun `solves part 1`() {
        val input = parseInput("test/day7/input")
        val solution = Solution.part1(input)

        println("Part 1: $solution")
    }

    @Test
    fun `solves part 2`() {
        val input = parseInput("test/day7/input")
        val solution = Solution.part2(input)

        println("Part 2: $solution")
    }
}