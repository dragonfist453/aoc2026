package day5

class Solution {
    companion object {
        fun part1(input: List<Button>): Int {
            val obtainableNumbers = mutableSetOf<Int>()

            for (a in input) {
                for (b in input) {
                    for (c in input) {
                        var result = "0"
                        result = a.performOperation(result)
                        result = b.performOperation(result)
                        result = c.performOperation(result)

                        obtainableNumbers += result.toInt()
                    }
                }
            }

            return obtainableNumbers.sum()
        }

        fun part2(input: List<Button>): Int {
            val obtainableNumbers = mutableSetOf<Int>()
            val visited = mutableSetOf<String>()
            val pending = ArrayDeque<String>()

            pending.addLast("0")

            while (pending.isNotEmpty()) {
                val current = pending.removeFirst()

                obtainableNumbers += current.toInt()

                for (button in input) {
                    val result = button.performOperation(current)
                    val next = if (result.length > 4) {
                        current
                    } else {
                        result
                    }

                    if (visited.add(next)) {
                        pending.addLast(next)
                    }
                }
            }

            return obtainableNumbers.sum()
        }
    }
}