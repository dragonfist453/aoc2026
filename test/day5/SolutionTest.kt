package day5

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String): List<Button> {
        return File(fileName).readLines()[0].split(" ").map{ Button.fromString(it) }
    }

    @Test
    fun `solves correctly for part1 sample`() {
        val input = parseInput("test/day5/sample_input")
        val solution = Solution.part1(input)

        assertEquals(4268, solution)
    }

    @Test
    fun `solves for part1`() {
        val input = parseInput("test/day5/input")
        val solution = Solution.part1(input)

        println("Part 1: $solution")
    }

    @Test
    fun `solves correctly for part2 sample`() {
        val input = parseInput("test/day5/sample_input")
        val solution = Solution.part2(input)

        assertEquals(35332647, solution)
    }

    @Test
    fun `solves for part2`() {
        val input = parseInput("test/day5/input")
        val solution = Solution.part2(input)

        println("Part 2: $solution")
    }
}