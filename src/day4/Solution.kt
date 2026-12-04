package day4

class Solution {
    companion object {
        fun part1(input: List<String>): Int {
            var result = 0

            for (barcode in input) {
                result += instructionCost(barcode)
            }

            return result
        }

        fun instructionCost(barcode: String): Int {
            var result = 0

            for (k in 1..barcode.length) {
                var works = true
                val colors = mutableMapOf<Int, Char>()

                for ((i, color) in barcode.withIndex()) {
                    if (color == '?') continue

                    val rangedKey = i % k
                    val filledColor = colors[rangedKey]
                    if (filledColor != null && filledColor != color) {
                        works = false
                        break
                    }
                    colors[rangedKey] = color
                }

                if (works) {
                    result = k
                    break
                }
            }

            return result
        }

        fun part2(input: String): Int {
            return instructionCost(input)
        }
    }
}