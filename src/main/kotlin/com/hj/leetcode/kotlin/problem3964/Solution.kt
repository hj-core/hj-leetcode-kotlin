package com.hj.leetcode.kotlin.problem3964

/**
 * LeetCode page: [3964. Minimum Lights to Illuminate a Road](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of lights.
    fun minLights(lights: IntArray): Int {
        val knownRange = IntArray(lights.size) { -1 }
        for ((i, v) in lights.withIndex()) {
            if (v > 0) {
                val l = maxOf(i - v, 0)
                val r = i + v
                knownRange[l] = r
            }
        }

        var litTo = -1
        var extra = 0
        for (i in lights.indices) {
            litTo = maxOf(litTo, knownRange[i])
            if (litTo < i) {
                extra++
                litTo = i + 2
            }
        }

        return extra
    }
}
