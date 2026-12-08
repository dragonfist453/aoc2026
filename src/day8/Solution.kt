package day8

class Solution {
    companion object {
        fun part1(input: Input): String {
            val seed = input.seed
            val startIndex = input.passwordStart - 1
            val len = input.passwordLen

            var n = 1
            var i = 0
            var current = seed
            while (current.length < (len + startIndex)) {
                val toAppend = current.substring(i..<i + n).reversed()
                current += toAppend

                println("N: $n, current: $current")

                i++
                n++
            }

            return current.substring(startIndex..<startIndex + len)
        }
    }
}