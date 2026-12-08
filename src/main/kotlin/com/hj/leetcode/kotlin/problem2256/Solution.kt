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
        var minIndex = n - 1
        for (j in n - 1 downTo 1) {
            prefixSum -= nums[j]
            suffixSum += nums[j]
            val diff = abs(prefixSum / j - suffixSum / (n - j))
            if (diff <= minDiff) {
                minIndex = j - 1
                minDiff = diff
            }
        }

        return minIndex
    }
}
