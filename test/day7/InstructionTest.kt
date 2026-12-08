package day7

import kotlin.test.Test
import kotlin.test.assertEquals

class InstructionTest {
    @Test
    fun `test each instruction parses correctly`() {
        val inputInstructionMap = mapOf(
            "A is at 10606,13707" to Fixed("A", Coordinate(10606, 13707)),
            "B is +17,-161 from A" to Relative("B", Coordinate(17, -161), "A"),
            "C is -91,+60 from D" to Relative("C", Coordinate(-91, 60), "D"),
            "E is at 10379,13888" to Fixed("E", Coordinate(10379, 13888)),
            "G is +0,-0 from H" to Relative("G", Coordinate(0, 0), "H"),
            "SHOVEL is between F and C" to Between("SHOVEL", "F", "C"),
            "F is at 9960,13817" to Fixed("F", Coordinate(9960, 13817)),
            "D is between E and B" to Between("D", "E", "B"),
        )

        for ((input, expected) in inputInstructionMap) {
            assertEquals(expected, Instruction.fromString(input))
        }
    }
}