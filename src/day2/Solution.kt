package day2

class Solution {
    companion object {
        fun solve(input: List<Waypoint>): Int {
            var result = 0

            // Starts at Red
            var current = Waypoint.Red

            val waypointCountMap = input.groupingBy { it.marker }.eachCount()

            val waypointOrder = listOf('r', 'v', 'b', 'g', 'y', 'o')

            // Construct ordered list
            val restructuredInput = mutableListOf<Waypoint>()
            for (waypointMarker in waypointOrder) {
                repeat(waypointCountMap.getOrDefault(waypointMarker, 0)) {
                    restructuredInput += Waypoint.fromMarker(waypointMarker)
                }
            }

            for (next in restructuredInput) {
                result += current.distanceTo(next)
                current = next
            }

            return result
        }
    }
}