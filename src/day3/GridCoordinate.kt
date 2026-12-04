package day3

data class GridCoordinate(
    val row: Int,
    val col: Int,
) {
    fun toPair() = Pair(row, col)

    fun inGrid(input: List<List<Any>>): Boolean {
        if (row !in input.indices) {
            return false
        }

        if (col !in input[0].indices) {
            return false
        }

        return true
    }
}
