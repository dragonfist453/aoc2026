package day1

import java.util.PriorityQueue

class Solution {
    data class NumCount(val num: Int, val count: Int)
    companion object {
        fun solve(input: List<Int>): Long {
            // O(n)
            val countMap = input.groupingBy { it }.eachCount()

            // For part 1, the comparator should be compareByDescending, as it's a maxHeap for max 3.
            // For part 2, it's a min heap
            val heap = PriorityQueue<NumCount>(compareBy { it.count })

            // O(n)
            for ((key, value) in countMap) {
                heap.offer(NumCount(key, value))
            }

            // O(1)
            val top3 = mutableListOf<Int>()
            repeat(3) {
                top3.add(heap.poll()!!.num)
            }

            var result = 1L
            for (ele in top3) {
                result *= ele
            }

            return result
        }
    }
}