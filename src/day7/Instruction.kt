package day7

sealed class Instruction(val name: String) {
    abstract val tag: String

    abstract fun getCoordinate(map: Map<String, Instruction>): Coordinate
    companion object {
        fun fromString(s: String): Instruction {
            return when {
                s.matches(Regex("\\w+ is at \\d+,\\d+")) -> {
                    val split = s.split(" ")

                    val tag = split[0]
                    val coordinate = split.last().split(",").let { nums ->
                        Coordinate(nums[0].toInt(), nums[1].toInt())
                    }

                    Fixed(tag, coordinate)
                }

                s.matches(Regex("\\w+ is ([-+])\\d+,([-+])\\d+ from \\w+")) -> {
                    val split = s.split(" ")

                    val tag = split[0]
                    val coordinate = split[2].split(",").let { nums ->
                        Coordinate(nums[0].toInt(), nums[1].toInt())
                    }
                    val fromTag = split.last()

                    Relative(tag, coordinate, fromTag)
                }

                s.matches(Regex("\\w+ is between \\w+ and \\w+")) -> {
                    val split = s.split(" ")

                    val tag = split[0]
                    val first = split[3]
                    val second = split[5]

                    Between(tag, first, second)
                }

                else -> throw IllegalArgumentException("Unknown instruction: $s")
            }
        }
    }
}
