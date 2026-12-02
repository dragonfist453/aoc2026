package day2

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    fun parseInput(fileName: String): List<Waypoint> = File(fileName).readLines()[0].map { Waypoint.fromMarker(it) }

    @Test
    fun `solves few examples correctly`() {
        val inputSolutionMap = mapOf(
            "test/day2/test_input1" to 33,
            "test/day2/test_input2" to 55,
            "test/day2/test_input3" to 103,
        )

        for ((fileName, expected) in inputSolutionMap) {
            val input = parseInput(fileName)
            val solution = Solution.solve(input)

            assertEquals(expected, solution)
        }
    }

    @Test
    fun `solves complex example`() {
        val input = parseInput("test/day2/input")
        val solution = Solution.solve(input)

        println("Solution is $solution")
    }
}