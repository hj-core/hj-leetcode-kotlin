package com.hj.leetcode.kotlin.problem672

/**
 * LeetCode page: [672. Bulb Switcher II](https://leetcode.com/problems/bulb-switcher-ii/);
 */
class Solution {
    // Complexity:
    // Time O(1) and Space O(1).
    fun flipLights(
        n: Int,
        presses: Int,
    ): Int {
        val n = minOf(3, n)
        val p = minOf(3, presses)
        return arrayOf(
            intArrayOf(0, 0, 0, 0),
            intArrayOf(1, 2, 2, 2),
            intArrayOf(1, 3, 4, 4),
            intArrayOf(1, 4, 7, 8),
        )[n][p]
    }
}
