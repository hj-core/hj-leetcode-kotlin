package com.hj.leetcode.kotlin.problem2104

/**
 * LeetCode page: [2104. Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(N) where N is the length of nums.
    fun subArrayRanges(nums: IntArray): Long {
        // Compute sum(max) - sum(min) instead of sum(max - min).
        val minIndices = mutableListOf<Int>()
        var minSum = 0L
        val maxIndices = mutableListOf<Int>()
        var maxSum = 0L
        var result = 0L
        for ((i, num) in nums.withIndex()) {
            while (minIndices.isNotEmpty() && num <= nums[minIndices.last()]) {
                val last = minIndices.removeLast()
                val run = last - (minIndices.lastOrNull() ?: -1)
                minSum -= nums[last].toLong() * run
            }
            minSum += num.toLong() * (i - (minIndices.lastOrNull() ?: -1))
            minIndices.add(i)

            while (maxIndices.isNotEmpty() && nums[maxIndices.last()] <= num) {
                val last = maxIndices.removeLast()
                val run = last - (maxIndices.lastOrNull() ?: -1)
                maxSum -= nums[last].toLong() * run
            }
            maxSum += num.toLong() * (i - (maxIndices.lastOrNull() ?: -1))
            maxIndices.add(i)

            result += maxSum - minSum
        }

        return result
    }
}
