package day8

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String): Input {
        val lines = File(fileName).readLines()
        val seed = lines[0].split(": ")[1]
        val passwordStart = lines[1].split(": ")[1].toInt()
        val passwordLen = lines[2].split(": ")[1].toInt()

        return Input(seed, passwordStart, passwordLen)
    }

    @Test
    fun `validate simple example for part 1`() {
        val input = parseInput("test/day8/sample_input")

        val solution = Solution.part1(input)
        assertEquals("dceacbed", solution)
    }

    @Test
    fun `solve complex example for part 1`() {
        val input = parseInput("test/day8/input")

        val solution = Solution.part1(input)
        println("Part 1: $solution")
    }
}