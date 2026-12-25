package com.hj.leetcode.kotlin.problem319

import kotlin.math.sqrt

/**
 * LeetCode page: [319. Bulb Switcher](https://leetcode.com/problems/bulb-switcher/);
 */
class Solution {
    // Complexity:
    // Time O(1) and Space O(1).
    fun bulbSwitch(n: Int): Int {
        // After n rounds, each position is toggled once for each of its factors.
        // Because only perfect squares have an odd number of factors, the number
        // of bulbs left on is the number of perfect squares <= n.
        return sqrt(n.toDouble()).toInt()
    }
}
