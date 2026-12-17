package com.hj.leetcode.kotlin.problem3738

/**
 * LeetCode page: [3738. Longest Non-Decreasing Subarray After Replacing at Most One Element](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of nums.
    fun longestSubarray(nums: IntArray): Int {
        val n = nums.size
        // dp[i & 3] := the length of the longest non-decreasing subarray starting at
        // index i (without replacement, with at most one replacement at j > i).
        val dp = Array(4) { intArrayOf(1, 1) }
        var maxLen = 1
        for (i in n - 2 downTo 0) {
            if (nums[i] <= nums[i + 1]) {
                dp[mod4(i)][0] = 1 + dp[mod4(i + 1)][0]
                dp[mod4(i)][1] = 1 + dp[mod4(i + 1)][1]
            } else {
                dp[mod4(i)][0] = 1
                dp[mod4(i)][1] = 2
            }
            if (i + 2 < n && nums[i] <= nums[i + 2]) {
                dp[mod4(i)][1] = maxOf(dp[mod4(i)][1], 2 + dp[mod4(i + 2)][0])
            }

            maxLen =
                maxOf(
                    maxLen,
                    // 1 for left extend
                    dp[mod4(i)][0].let { if (0 < i) it + 1 else it },
                    dp[mod4(i)][1],
                )
        }

        return maxLen
    }

    private fun mod4(i: Int): Int = i and 3
}
