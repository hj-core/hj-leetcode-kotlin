package com.hj.leetcode.kotlin.problem2256

import kotlin.math.abs

/**
 * LeetCode page: [2256. Minimum Average Difference](https://leetcode.com/problems/minimum-average-difference/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of nums.
    fun minimumAverageDifference(nums: IntArray): Int {
        val n = nums.size
        var prefixSum = nums.sumOf { it.toLong() }
        var suffixSum = 0L
        var minDiff = prefixSum / n
        var minNextIndex = n
        for (next in n - 1 downTo 1) {
            prefixSum -= nums[next]
            suffixSum += nums[next]
            val diff = abs(prefixSum / next - suffixSum / (n - next))
            if (diff <= minDiff) {
                minNextIndex = next
                minDiff = diff
            }
        }

        return minNextIndex - 1
    }
}
