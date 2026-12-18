package com.hj.leetcode.kotlin.problem3500

/**
 * LeetCode page: [3500. Minimum Cost to Divide Array Into Subarrays](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/);
 */
class Solution {
    // Complexity:
    // Time O(N^2) and Space O(N) where N is the length of nums and costs.
    fun minimumCost(
        nums: IntArray,
        cost: IntArray,
        k: Int,
    ): Long {
        val n = nums.size
        val suffixNumsSum = LongArray(n + 1)
        val suffixCostSum = LongArray(n + 1)
        for (i in n - 1 downTo 0) {
            suffixNumsSum[i] = nums[i] + suffixNumsSum[i + 1]
            suffixCostSum[i] = cost[i] + suffixCostSum[i + 1]
        }

        // dp[i]:= minimumCost(nums[i..], cost[i..], k)
        val dp = LongArray(n + 1)
        for (i in n - 1 downTo 0) {
            dp[i] = (suffixNumsSum[i] + k) * suffixCostSum[i]
            for (j in (i + 1)..<n) {
                dp[i] =
                    minOf(
                        dp[i],
                        dp[j] + (suffixNumsSum[i] - suffixNumsSum[j] + k) * suffixCostSum[i],
                    )
            }
        }
        return dp[0]
    }
}
