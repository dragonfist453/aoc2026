package day7

class Solution {
    companion object {
        fun part1(instructions: List<Instruction>): Coordinate {
            val map = mutableMapOf<String, Instruction>()

            for (instruction in instructions) {
                map += instruction.tag to instruction
            }

            return map["SHOVEL"]!!.getCoordinate(map)
        }

        fun part2(instructions: List<Instruction>): Coordinate {
            val map = mutableMapOf<String, Instruction>()

            for (instruction in instructions) {
                map += instruction.tag to instruction
            }

            return map["X"]!!.getCoordinate(map)
        }
    }
}