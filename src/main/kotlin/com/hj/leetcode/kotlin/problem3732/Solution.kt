package com.hj.leetcode.kotlin.problem3732

import kotlin.math.abs

/**
 * LeetCode page: [3732. Maximum Product of Three Elements After One Replacement](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/);
 */
class Solution {
    // Complexity:
    // Time O(N) and Space O(1) where N is the length of nums.
    fun maxProduct(nums: IntArray): Long {
        var sum = 0
        var max = 0
        for (i in nums.indices) {
            val a = abs(nums[i])
            sum = maxOf(sum, a + max)
            max = maxOf(max, a)
        }
        return 100_000L * (sum - max) * max
    }
}
