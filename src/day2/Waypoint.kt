package day2

enum class Waypoint(val marker: Char, val index: Int) {
    Red('r', 0),
    Orange('o', 1),
    Yellow('y', 2),
    Green('g', 3),
    Blue('b', 4),
    Violet('v', 5);

    fun distanceTo(other: Waypoint): Int {
        val circularDistance = (other.index - this.index + 6) % 6
        return if (circularDistance == 0) 6 else circularDistance
    }

    companion object {
        fun fromMarker(marker: Char): Waypoint {
            return entries.find { it.marker == marker }!!
        }

        fun fromIndex(index: Int): Waypoint {
            return entries.find { it.index == index }!!
        }
    }
}