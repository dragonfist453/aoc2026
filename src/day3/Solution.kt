package day3

class Solution {
    companion object {
        fun getTreesSet(input: List<List<Char>>): Set<GridCoordinate> {
            val result = mutableSetOf<GridCoordinate>()

            for (row in input.indices) {
                for (col in input[row].indices) {
                    if (input[row][col] == '#') {
                        result += GridCoordinate(row, col)
                    }
                }
            }

            return result
        }

        fun part1(input: List<List<Char>>): Int {
            val trees = getTreesSet(input)

            val resultSquares = mutableSetOf<Set<GridCoordinate>>()

            for (a in trees) {
                for (b in trees) {
                    if (a == b) continue

                    val distanceRow = b.row - a.row
                    val distanceCol = b.col - a.col

                    if (distanceRow != distanceCol) continue

                    val c = GridCoordinate(b.row, a.col)
                    val d = GridCoordinate(a.row, b.col)

                    if (c in trees && d in trees) {
                        resultSquares += setOf(a, b, c, d)
                    }
                }
            }

            return resultSquares.size
        }

        fun part2(input: List<List<Char>>): Int {
            val trees = getTreesSet(input)

            val resultSquares = mutableSetOf<Set<GridCoordinate>>()

            for (a in trees) {
                for (b in trees) {
                    if (a == b) continue

                    val distanceRow = b.row - a.row
                    val distanceCol = b.col - a.col

                    val c = GridCoordinate(a.row - distanceCol, a.col + distanceRow)
                    val d = GridCoordinate(b.row - distanceCol, b.col + distanceRow)

                    if (c in trees && d in trees) {
                        resultSquares += setOf(a, b, c, d)
                    }
                }
            }

            return resultSquares.size
        }
    }
}